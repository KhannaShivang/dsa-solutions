/**
 * Problem: 2295. Replace Elements in an Array
 * Difficulty: Medium
 * Language: Java
 * Runtime: 11ms
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/replace-elements-in-an-array/
 */

1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        HashMap<Integer,Integer>map=new HashMap<>();
4        int n=nums.length;
5        for(int i=0;i<n;i++){
6            map.put(nums[i],i);
7        }
8        for(int []o:operations){
9            int idx=map.remove(o[0]);
10            nums[idx]=o[1];
11            map.put(o[1],idx);
12        }
13        return nums;
14    }
15}
