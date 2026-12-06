/**
 * Problem: 2545. Sort the Students by Their Kth Score
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/sort-the-students-by-their-kth-score/
 */

1class Solution {
2    public int[][] sortTheStudents(int[][] score, int k) {
3        Arrays.sort(score,(a,b)->b[k]-a[k]);
4        return score;
5    }
6}
