/**
 * Problem: 1366. Rank Teams by Votes
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/rank-teams-by-votes/
 */

class Solution {
    public String rankTeams(String[] votes) {
        int m=votes.length;
        int n=votes[0].length();
        int[]score=new int[26];
        for(int j=0;j<n;j++){
            for(int i=0;i<m;i++){
                int ch=votes[i].charAt(j)-'A';
                score[ch]+=n-j;
            }
        }
        List<int[]>teams=new ArrayList<>();
        for(int i=0;i<26;i++){
            if(score[i]>0){
                teams.add(new int[]{i,score[i]});
            }
        }
        Collections.sort(teams,(a,b)->a[1]==b[1]?a[0]-b[0]:b[1]-a[1]);
        StringBuilder sb=new StringBuilder();
        for(int[]team:teams){
            sb.append((char)(team[0]+'A'));
        }
        return sb.toString();
    }
}
