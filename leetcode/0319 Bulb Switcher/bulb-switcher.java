/**
 * Problem: 319. Bulb Switcher
 * Difficulty: Medium
 * Language: Java
 * Runtime: 0
ms
 * Memory: 41.63
MB
 * LeetCode: https://leetcode.com/problems/bulb-switcher/
 */

class Solution {
    public int bulbSwitch(int n) {
        if(n==0)return 0;
        int count=0;
        for(long i=1;i*i<=n;i++){
            count++;
        }
        return count;
    }
}
