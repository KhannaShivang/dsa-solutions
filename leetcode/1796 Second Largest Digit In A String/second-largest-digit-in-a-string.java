/**
 * Problem: 1796. Second Largest Digit in a String
 * Difficulty: Easy
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/second-largest-digit-in-a-string/
 */

class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int sMax=-1;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int curr=ch-'0';
                if(curr==max)continue;
                if(curr>max){
                    sMax=max;
                    max=curr;
                }
                else if(curr>sMax){
                    sMax=curr;
                }
            }
        }
        return sMax;
    }
}
