/**
 * Problem: 2060. Check if an Original String Exists Given Two Encoded Strings
 * Difficulty: Hard
 * Language: Java
 * Runtime: 157
ms
 * Memory: 282.90
MB
 * LeetCode: https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/
 */

class Solution {
    Boolean[][][]dp;
    private boolean helper(int i,char[]str1,int j,char[]str2,int diff){
        if(i==str1.length&&j==str2.length){
            return diff==999;
        }
        if(dp[i][j][diff]!=null)return dp[i][j][diff];
       //check for all digit from current string 1
        int num=0;
        for(int k=i;k<str1.length&&k<i+3&&Character.isDigit(str1[k]);k++){
            num=num*10+str1[k]-'0';
            if(helper(k+1,str1,j,str2,diff+num))return dp[i][j][diff]=true;
        }
        num=0;
        for(int k=j;k<str2.length&&k<j+3&&Character.isDigit(str2[k]);k++){
            num=num*10+str2[k]-'0';
            if(helper(i,str1,k+1,str2,diff-num))return dp[i][j][diff]=true;
        }
        if(diff>999&&j<str2.length&&Character.isAlphabetic(str2[j])){
            if(helper(i,str1,j+1,str2,diff-1))return dp[i][j][diff]=true;
        }
        else if(diff<999&&i<str1.length&&Character.isAlphabetic(str1[i])){
            if(helper(i+1,str1,j,str2,diff+1))return dp[i][j][diff]=true;
        }
        else if(diff==999&&i<str1.length&&j<str2.length&&str1[i]==str2[j]){
            if(helper(i+1,str1,j+1,str2,diff))return dp[i][j][diff]=true;
        }
        return dp[i][j][diff]=false;

    }
    public boolean possiblyEquals(String s1, String s2) {
        dp=new Boolean[s1.length()+1][s2.length()+1][2000];
        return helper(0,s1.toCharArray(),0,s2.toCharArray(),999);
    }
}
