/**
 * Problem: 2076. Process Restricted Friend Requests
 * Difficulty: Hard
 * Language: Java
 * Runtime: 44
ms
 * Memory: 46.54
MB
 * LeetCode: https://leetcode.com/problems/process-restricted-friend-requests/
 */

1class Solution {
2    private int find(int u,int[]parent){
3        if(parent[u]==u)return u;
4        return parent[u]=find(parent[u],parent);
5    }
6    private boolean canMakeFriend(int u,int v,int[][]restrictions,int[]parent,int[]rank){
7        int pu=find(u,parent);
8        int pv=find(v,parent);
9        if(pu==pv)return true;
10        for(int[]r:restrictions){
11            int pr0=find(r[0],parent);
12            int pr1=find(r[1],parent);
13            if((pr0==pu&&pr1==pv)||(pr0==pv&&pr1==pu))return false;
14        }
15        if(rank[u]<rank[v]){
16            parent[pu]=pv;
17        }
18        else if(rank[u]>rank[v]){
19            parent[pv]=pu;
20        }
21        else{
22            rank[u]++;
23            parent[pv]=pu;
24        }
25        return true;
26    }
27    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
28        if(n==0)return null;
29        int[]parent=new int[n];
30        int[]rank=new int[n];
31        for(int i=0;i<n;i++){
32            parent[i]=i;
33        }
34        int l=requests.length;
35        boolean[]res=new boolean[l];
36        for(int i=0;i<l;i++){
37            int u=requests[i][0];
38            int v=requests[i][1];
39            if(canMakeFriend(u,v,restrictions,parent,rank)){
40                res[i]=true;
41            }
42        }
43        return res;
44    }
45}
