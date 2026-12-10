/**
 * Problem: 2295. Replace Elements in an Array
 * Difficulty: Medium
 * Language: Java
 * Runtime: 0 ms
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/replace-elements-in-an-array/
 */

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int []o:operations){
            int idx=map.remove(o[0]);
            nums[idx]=o[1];
            map.put(o[1],idx);
        }
        return nums;
    }
}
