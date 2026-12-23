/**
 * Problem: 2012. Sum of Beauty in the Array
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/sum-of-beauty-in-the-array/
 */

class Solution {
    public int sumOfBeauties(int[] nums) {
        int n=nums.length;
        int rightMin[]=new int[n];
        rightMin[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            rightMin[i]=Math.min(rightMin[i+1],nums[i]);
        }
        int sumOfBeauty=0;
        int leftMax=nums[0];
        for(int i=1;i<n-1;i++){
            if(leftMax<nums[i]&&nums[i]<rightMin[i+1]){
                sumOfBeauty+=2;
            }
            else if(nums[i-1]<nums[i]&&nums[i]<nums[i+1]){
                sumOfBeauty++;
            }
            leftMax=Math.max(leftMax,nums[i]);
        }
        return sumOfBeauty;
    }
}
