/**
 * Problem: 3732. Maximum Product of Three Elements After One Replacement
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
 */

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        return Math.max(Math.max((long)nums[n-1]*nums[n-2]*(long)1e5,
                    (long)nums[0]*nums[1]*(long)1e5),(long)nums[0]*nums[n-1]*(long)-1e5);
    }
}
