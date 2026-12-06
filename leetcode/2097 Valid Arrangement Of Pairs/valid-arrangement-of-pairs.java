/**
 * Problem: 2097. Valid Arrangement of Pairs
 * Difficulty: Hard
 * Language: Java
 * Runtime: 1 ms
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/valid-arrangement-of-pairs/
 */

class Solution {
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
        Stack<Integer>stack=new Stack<>();
        stack.push(start);
        while(!stack.isEmpty()){
            int curr=stack.peek();
            if(graph.containsKey(curr)&&graph.get(curr).size()>0){
                int next=graph.get(curr).poll();
                stack.push(next);
            }
            else{
                eulerPath.add(stack.pop());
            }
        }
        int[][]res=new int[n][2];
        int idx=0;
        for(int i=eulerPath.size()-1;i>0;i--){
            res[idx][0]=eulerPath.get(i);
            res[idx++][1]=eulerPath.get(i-1);
        }
        return res;
    }
}
