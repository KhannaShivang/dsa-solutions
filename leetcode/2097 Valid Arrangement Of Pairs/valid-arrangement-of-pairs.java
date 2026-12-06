/**
 * Problem: 2097. Valid Arrangement of Pairs
 * Difficulty: Hard
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/valid-arrangement-of-pairs/
 */

1class Solution {
2    public int[][] validArrangement(int[][] pairs) {
3        int n=pairs.length;
4        HashMap<Integer,Integer>indegree=new HashMap<>();
5        HashMap<Integer,Queue<Integer>>graph=new HashMap<>();
6        HashMap<Integer,Integer>outdegree=new HashMap<>();
7        for(int i=0;i<n;i++){
8            int start=pairs[i][0];
9            int end=pairs[i][1];
10            graph.computeIfAbsent(start,x->new LinkedList<>()).add(end);
11            indegree.put(end,indegree.getOrDefault(end,0)+1);
12            outdegree.put(start,outdegree.getOrDefault(start,0)+1);
13        }
14        int start=pairs[0][0];
15        for(int key:graph.keySet()){
16            if(outdegree.getOrDefault(key,0)-indegree.getOrDefault(key,0)==1){
17                start=key;
18                break;
19            }
20        }
21        List<Integer>eulerPath=new ArrayList<>();
22        Stack<Integer>stack=new Stack<>();
23        stack.push(start);
24        while(!stack.isEmpty()){
25            int curr=stack.peek();
26            if(graph.containsKey(curr)&&graph.get(curr).size()>0){
27                int next=graph.get(curr).poll();
28                stack.push(next);
29            }
30            else{
31                eulerPath.add(stack.pop());
32            }
33        }
34        int[][]res=new int[n][2];
35        int idx=0;
36        for(int i=eulerPath.size()-1;i>0;i--){
37            res[idx][0]=eulerPath.get(i);
38            res[idx++][1]=eulerPath.get(i-1);
39        }
40        return res;
41    }
42}
43
