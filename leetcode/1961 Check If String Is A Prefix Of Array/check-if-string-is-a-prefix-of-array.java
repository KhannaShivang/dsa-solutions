/**
 * Problem: 1961. Check If String Is a Prefix of Array
 * Difficulty: Easy
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(String word:words){
            sb.append(word);
            if(sb.length()>s.length())return false;
            if(sb.toString().equals(s))return true;
        }
        return false;
    }
}
