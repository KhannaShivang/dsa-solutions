/**
 * Problem: 2097. Valid Arrangement of Pairs
 * Difficulty: Hard
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/valid-arrangement-of-pairs/
 */

class Solution {
    private void getPath(int start,HashMap<Integer,Queue<Integer>>graph,List<Integer>eulerPath){
        Queue<Integer>q=graph.getOrDefault(start,new LinkedList<>());
        while(!q.isEmpty()){
            int curr=q.poll();
            getPath(curr,graph,eulerPath);
        }
        eulerPath.add(start);
    }
    public int[][] validArrangement(int[][] pairs) {
        int n=pairs.length;
        HashMap<Integer,Integer>indegree=new HashMap<>();
        HashMap<Integer,Queue<Integer>>graph=new HashMap<>();
        HashMap<Integer,Integer>outdegree=new HashMap<>();
        for(int i=0;i<n;i++){
            int start=pairs[i][0];
            int end=pairs[i][1];
            graph.computeIfAbsent(start,x->new LinkedList<>()).add(end);
            indegree.put(end,indegree.getOrDefault(end,0)+1);
            outdegree.put(start,outdegree.getOrDefault(start,0)+1);
        }
        int start=pairs[0][0];
        for(int key:graph.keySet()){
            if(outdegree.getOrDefault(key,0)-indegree.getOrDefault(key,0)==1){
                start=key;
                break;
            }
        }
        List<Integer>eulerPath=new ArrayList<>();
        getPath(start,graph,eulerPath);
        int[][]res=new int[n][2];
        int idx=0;
        for(int i=eulerPath.size()-1;i>0;i--){
            res[idx][0]=eulerPath.get(i);
            res[idx++][1]=eulerPath.get(i-1);
        }
        return res;
    }
}
