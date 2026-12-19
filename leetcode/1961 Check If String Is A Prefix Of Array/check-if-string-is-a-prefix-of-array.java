/**
 * Problem: 1961. Check If String Is a Prefix of Array
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1
ms
 * Memory: 42.94
MB
 * LeetCode: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int wordIdx=0;
        int idx=0;
        int sIdx=0;
        int n=words.length;   
        int l=s.length();
        while(sIdx<l&&idx<n){
            if(s.charAt(sIdx)!=words[idx].charAt(wordIdx))return false;
            sIdx++;
            wordIdx++;
            if(wordIdx==words[idx].length()){
                wordIdx=0;
                idx++;
            }
        }
        return sIdx==l&&wordIdx==0;
    }
}
