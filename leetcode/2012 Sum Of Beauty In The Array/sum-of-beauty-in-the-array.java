/**
 * Problem: 2012. Sum of Beauty in the Array
 * Difficulty: Medium
 * Language: Java
 * Runtime: 5ms
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/sum-of-beauty-in-the-array/
 */

class Solution {
    public int sumOfBeauties(int[] nums) {
        int n=nums.length;
        int leftMax[]=new int[n];
        int rightMin[]=new int[n];
        leftMax[0]=nums[0];
        rightMin[n-1]=nums[n-1];
        for(int i=1;i<n;i++){
            leftMax[i]=Math.max(leftMax[i-1],nums[i]);
            rightMin[n-1-i]=Math.min(rightMin[n-i],nums[n-1-i]);
        }
        int sumOfBeauty=0;
        for(int i=1;i<n-1;i++){
            if(leftMax[i-1]<nums[i]&&nums[i]<rightMin[i+1]){
                sumOfBeauty+=2;
            }
            else if(nums[i-1]<nums[i]&&nums[i]<nums[i+1]){
                sumOfBeauty++;
            }
        }
        return sumOfBeauty;
    }
}
