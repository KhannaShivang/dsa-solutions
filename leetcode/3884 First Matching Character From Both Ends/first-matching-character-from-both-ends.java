/**
 * Problem: 3884. First Matching Character From Both Ends
 * Difficulty: Easy
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/first-matching-character-from-both-ends/
 */

class Solution {
    public int firstMatchingIndex(String s) {
        int l=0;
        int r=s.length()-1;
        while(l<=r){
            if(s.charAt(l)==s.charAt(r))return l;
            l++;
            r--;
        }
        return -1;
    }
}
