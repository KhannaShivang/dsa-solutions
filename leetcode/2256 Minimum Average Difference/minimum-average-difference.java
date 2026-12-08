/**
 * Problem: 2256. Minimum Average Difference
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/minimum-average-difference/
 */

1class Solution {
2    public int minimumAverageDifference(int[] nums) {
3        int n=nums.length;
4        int[]right=new int[n];
5        int sum=0;
6        for(int i=n-1;i>=0;i--){
7            sum+=nums[i];
8            right[i]=sum/(n-i);
9        }
10        sum=0;
11        int minAbs=right[n-1];
12        int idx=n-1;
13        for(int i=0;i<n-1;i++){
14            sum+=nums[i];
15            int diff=Math.abs(sum/(i+1)-right[i+1]);
16            if(diff<minAbs){
17                minAbs=diff;
18                idx=i;
19            }
20        }
21        return idx;
22    }
23}
