/**
 * Problem: 2944. Minimum Number of Coins for Fruits
 * Difficulty: Medium
 * Language: Java
 * Runtime: 27
ms
 * Memory: 87.40
MB
 * LeetCode: https://leetcode.com/problems/minimum-number-of-coins-for-fruits/
 */

class Solution {
    Integer[][]dp;
    private int helper(int idx,int canTake,int[]prices){
        if(idx==prices.length)return 0;
        if(dp[idx][canTake]!=null)return dp[idx][canTake];
        int take=prices[idx]+helper(idx+1,Math.min(prices.length,2*(idx+1)),prices);
        int skip=Integer.MAX_VALUE;
        if(idx<canTake){
            skip=helper(idx+1,canTake,prices);
        }
        return dp[idx][canTake]=Math.min(take,skip);
    }
    public int minimumCoins(int[] prices) {
        dp=new Integer[prices.length][prices.length+1];
        return helper(0,0,prices);
    }
}
