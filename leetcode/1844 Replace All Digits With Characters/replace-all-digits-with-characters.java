/**
 * Problem: 1844. Replace All Digits with Characters
 * Difficulty: Easy
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/replace-all-digits-with-characters/
 */

class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++){
            if(i%2==1){
                sb.append((char)(s.charAt(i-1)+(s.charAt(i)-'0')));
            }
            else sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}
