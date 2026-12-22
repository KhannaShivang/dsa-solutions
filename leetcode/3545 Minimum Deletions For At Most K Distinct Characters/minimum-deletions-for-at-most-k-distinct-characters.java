/**
 * Problem: 3545. Minimum Deletions for At Most K Distinct Characters
 * Difficulty: Easy
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
 */

class Solution {
    public int minDeletion(String s, int k) {
        int[]freq=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                pq.offer(freq[i]);
            }
        }
        int deletions=0;
        while(pq.size()>k){
            deletions+=pq.poll();
        }
        return deletions;
    }
}
