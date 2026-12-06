/**
 * Problem: 2545. Sort the Students by Their Kth Score
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/sort-the-students-by-their-kth-score/
 */

class Solution {
    public int[][] sortTheStudents(int[][] score, int k) {
        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->b[k]-a[k]);
        for(int[]row:score){
            pq.offer(row);
        }
        int n=score.length;
        int[][]res=new int[n][];
        int idx=0;
        while(!pq.isEmpty()){
            res[idx++]=pq.poll();
        }
        return res;
    }
}
