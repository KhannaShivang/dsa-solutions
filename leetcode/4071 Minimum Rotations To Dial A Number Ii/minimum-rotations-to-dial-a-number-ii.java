/**
 * Problem: 4071. Minimum Rotations to Dial a Number II
 * Difficulty: Medium
 * Language: Java
 * Runtime: 54
ms
 * Memory: 47.11
MB
 * LeetCode: https://leetcode.com/problems/minimum-rotations-to-dial-a-number-ii/
 */

class Solution {
    public int minRotations(int n, String s) {
        int[]sufix=new int[n];
        sufix[n-1]=0;
        for(int i=n-2;i>=0;i--){
            int curr=Math.abs(s.charAt(i+1)-s.charAt(i));
            sufix[i]=sufix[i+1]+Math.min(curr,10-curr);
        }
        int res=0;
        char last='0';
        for(int i=0;i<n;i++){
            int curr=Math.abs(s.charAt(i)-last);
            last=s.charAt(i);
            res+=Math.min(curr,10-curr);
        }
        int prefix=0;
        last='0';
        for(int i=0;i<n;i++){
            int withLastChar=Math.abs(last-s.charAt(n-1));
            int curr=prefix+Math.min(withLastChar,10-withLastChar)+sufix[i];
            res=Math.min(res,curr);
            int withNextChar=Math.abs(last-s.charAt(i));
            prefix+=Math.min(withNextChar,10-withNextChar);
            last=s.charAt(i);
        }
        return res;
    }
}
