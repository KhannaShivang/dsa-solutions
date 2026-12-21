/**
 * Problem: 2060. Check if an Original String Exists Given Two Encoded Strings
 * Difficulty: Hard
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/
 */

class Solution {
    HashMap<String,Boolean>map;
    private boolean helper(int i,char[]str1,int j,char[]str2,int diff){
        if(i==str1.length&&j==str2.length){
            return diff==0;
        }
        String key=i+":"+j+":"+diff;
        if(map.containsKey(key))return map.get(key);
       //check for all digit from current string 1
        int num=0;
        boolean res=false;
        for(int k=i;k<str1.length&&k<i+3&&Character.isDigit(str1[k]);k++){
            num=num*10+str1[k]-'0';
            if(helper(k+1,str1,j,str2,diff+num))res|=true;
        }
        num=0;
        for(int k=j;k<str2.length&&k<j+3&&Character.isDigit(str2[k]);k++){
            num=num*10+str2[k]-'0';
            if(helper(i,str1,k+1,str2,diff-num))res|=true;
        }
        if(diff>0&&j<str2.length&&Character.isAlphabetic(str2[j])){
            if(helper(i,str1,j+1,str2,diff-1))res|=true;
        }
        else if(diff<0&&i<str1.length&&Character.isAlphabetic(str1[i])){
            if(helper(i+1,str1,j,str2,diff+1))res|=true;
        }
        else if(diff==0&&i<str1.length&&j<str2.length&&str1[i]==str2[j]){
            if(helper(i+1,str1,j+1,str2,diff))res|=true;
        }
        map.put(key,res);
        return res;

    }
    public boolean possiblyEquals(String s1, String s2) {
        map=new HashMap<>();
        return helper(0,s1.toCharArray(),0,s2.toCharArray(),0);
    }
}
