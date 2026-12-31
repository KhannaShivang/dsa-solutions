/**
 * Problem: 1791. Find Center of Star Graph
 * Difficulty: Easy
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/find-center-of-star-graph/
 */

class Solution {
    public int findCenter(int[][] edges) {
        if(edges[0][0]==edges[1][0]||edges[0][0]==edges[1][1])return edges[0][0];
        return edges[0][1];
    }
}
