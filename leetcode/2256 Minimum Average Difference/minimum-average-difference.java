/**
 * Problem: 2256. Minimum Average Difference
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/minimum-average-difference/
 */

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int[]right=new int[n];
        int sum=0;
        for(int i=n-1;i>=0;i--){
            sum+=nums[i];
            right[i]=sum/(n-i);
        }
        sum=0;
        int minAbs=right[n-1];
        int idx=n-1;
        for(int i=0;i<n-1;i++){
            sum+=nums[i];
            int diff=Math.abs(sum/(i+1)-right[i+1]);
            if(diff<minAbs){
                minAbs=diff;
                idx=i;
            }
        }
        return idx;
    }
}
