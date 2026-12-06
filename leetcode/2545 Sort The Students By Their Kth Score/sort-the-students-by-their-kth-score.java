/**
 * Problem: 2545. Sort the Students by Their Kth Score
 * Difficulty: Medium
 * Language: Java
 * Runtime: 2
ms
 * Memory: 55.69
MB
 * LeetCode: https://leetcode.com/problems/sort-the-students-by-their-kth-score/
 */

1class Solution {
2    public int[][] sortTheStudents(int[][] score, int k) {
3        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->b[k]-a[k]);
4        for(int[]row:score){
5            pq.offer(row);
6        }
7        int n=score.length;
8        int[][]res=new int[n][];
9        int idx=0;
10        while(!pq.isEmpty()){
11            res[idx++]=pq.poll();
12        }
13        return res;
14    }
15}
