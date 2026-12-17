/**
 * Problem: 3872. Longest Arithmetic Sequence After Changing At Most One Element
 * Difficulty: Medium
 * Language: Java
 * Runtime: 17
ms
 * Memory: 161.75
MB
 * LeetCode: https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
 */

class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int[]left=new int[n];
        int right[]=new int[n];
        left[0]=1;
        left[1]=2;
        right[n-1]=1;
        right[n-2]=2;
        for(int i=2;i<n;i++){
            if(nums[i-1]-nums[i]==nums[i-2]-nums[i-1]){
                left[i]=left[i-1]+1;
            }
            else{
                left[i]=2;
            }
            int j=n-1-i;
            if(nums[j]-nums[j+1]==nums[j+1]-nums[j+2]){
                right[j]=right[j+1]+1;
            }
            else right[j]=2;
        }
        int max=Math.min(right[0]+1,n);
        for(int i=1;i<n-1;i++){
            max=Math.max(max,right[i]+1);
            int leftDiff=0;
            int rightDiff=0;
            if(i!=1)leftDiff=nums[i-2]-nums[i-1];
            if(i!=n-2)rightDiff=nums[i+1]-nums[i+2];
            if(i!=1&&i!=n-2&&leftDiff==rightDiff&&nums[i-1]-nums[i+1]==2*leftDiff){
                max=Math.max(left[i-1]+right[i+1]+1,max);
            }
            else if(i!=1&&nums[i-1]-nums[i+1]==2*leftDiff){
                max=Math.max(max,left[i-1]+2);
            }
            else if(i!=n-1&&nums[i-1]-nums[i+1]==2*rightDiff){
                max=Math.max(max,right[i+1]+2);
            }
            
        }
        return max;
    }
}
