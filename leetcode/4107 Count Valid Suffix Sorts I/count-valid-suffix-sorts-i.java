/**
 * Problem: 4107. Count Valid Suffix Sorts I
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/count-valid-suffix-sorts-i/
 */

class Solution {
    public int countSuffix(int[] nums, int[] target) {
        int n=nums.length;
        int start=-1;
        int end=-1;
        for(int i=0;i<n;i++){
            if(nums[i]==target[i]){
                start=i;
            }
            else{
                break;
            }
        }
        for(int i=n-1;i>0;i--){
            if(target[i]>target[i-1]){
                end=i;
                break;
            }
        }
        System.out.println(start+" "+end);
        if(start==-1){
            return end==-1?1:0;
        }
        int count=0;
        for(int i=0;i<=start+1;i++){
            if(i>=end)count++;
        }
        return count;
    }
}
