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
    private boolean canMakeFriend(int u,int v,int[][]restrictions,int[]parent,int[]rank){
        int pu=find(u,parent);
        int pv=find(v,parent);
        if(pu==pv)return true;
        for(int[]r:restrictions){
            int pr0=find(r[0],parent);
            int pr1=find(r[1],parent);
            if((pr0==pu&&pr1==pv)||(pr0==pv&&pr1==pu))return false;
        }
        if(rank[u]<rank[v]){
            parent[pu]=pv;
        }
        else if(rank[u]>rank[v]){
            parent[pv]=pu;
        }
        else{
            rank[u]++;
            parent[pv]=pu;
        }
        return true;
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        if(n==0)return null;
        int[]parent=new int[n];
        int[]rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        int l=requests.length;
        boolean[]res=new boolean[l];
        for(int i=0;i<l;i++){
            int u=requests[i][0];
            int v=requests[i][1];
            if(canMakeFriend(u,v,restrictions,parent,rank)){
                res[i]=true;
            }
        }
        return res;
    }
}
