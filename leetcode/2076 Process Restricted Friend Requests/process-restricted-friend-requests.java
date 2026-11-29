/**
 * Problem: 2076. Process Restricted Friend Requests
 * Difficulty: Hard
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/process-restricted-friend-requests/
 */

class Solution {
    private int find(int u,int[]parent){
        if(parent[u]==u)return u;
        return parent[u]=find(parent[u],parent);
    }
    private void union(int u,int v,int[]parent){
        int pu=find(u,parent);
        int pv=find(v,parent);
        if(pu!=pv){
            parent[pv]=pu;
        }
    }
    private boolean canMakeFriend(int u,int v,int[][]restrictions,int[]parent){
        union(u,v,parent);
        for(int[]r:restrictions){
            if(find(r[0],parent)==find(r[1],parent))return false;
        }
        return true;
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[]parent=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        int l=requests.length;
        boolean[]res=new boolean[l];
        for(int i=0;i<l;i++){
            int u=requests[i][0];
            int v=requests[i][1];
            if(canMakeFriend(u,v,restrictions,parent.clone())){
                union(u,v,parent);
                res[i]=true;
            }
        }
        return res;
    }
}
