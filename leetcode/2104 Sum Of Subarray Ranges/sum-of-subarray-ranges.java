/**
 * Problem: 2104. Sum of Subarray Ranges
 * Difficulty: Medium
 * Language: Java
 * Runtime: 15
ms
 * Memory: 46.08
MB
 * LeetCode: https://leetcode.com/problems/sum-of-subarray-ranges/
 */

class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int min=Integer.MAX_VALUE;
            int max=Integer.MIN_VALUE;
            for(int j=i;j<n;j++){
                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);
                sum+=max-min;
            }
        }
        return sum;
    }
}
