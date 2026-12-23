/**
 * Problem: 2262. Total Appeal of A String
 * Difficulty: Hard
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/total-appeal-of-a-string/
 */

class Solution {
    public long appealSum(String s) {
       int n=s.length();
       int lastIdx[]=new int[26];
       Arrays.fill(lastIdx,-1);
       long totalAppealScore=0;
       long currAppealScore=0;
       for(int i=0;i<n;i++){
        int currChar=s.charAt(i)-'a';
        currAppealScore=currAppealScore+i-lastIdx[currChar];
        totalAppealScore+=currAppealScore;
        lastIdx[currChar]=i;
       }
       return totalAppealScore;
    }
}
