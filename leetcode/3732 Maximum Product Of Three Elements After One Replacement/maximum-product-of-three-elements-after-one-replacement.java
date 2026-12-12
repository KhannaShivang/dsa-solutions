/**
 * Problem: 3732. Maximum Product of Three Elements After One Replacement
 * Difficulty: Medium
 * Language: Java
 * Runtime: 0 ms
 * Memory: 97.02
MB
 * LeetCode: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
 */

class Solution {
    public long maxProduct(int[] nums) {
        long min=Integer.MAX_VALUE;
        long sMin=Integer.MAX_VALUE;
        long max=Integer.MIN_VALUE;
        long sMax=Integer.MIN_VALUE;
        for(int i:nums){
            if(i>max){
                sMax=max;
                max=i;
            }
            else if(i>sMax){
                sMax=i;
            }
            if(i<min){
                sMin=min;
                min=i;
            }
            else if(i<sMin){
                sMin=i;
            }
        }
        return Math.max(min*max*(long)-1e5,Math.max(max*sMax*(long)1e5,min*sMin*(long)1e5));
    }
}
