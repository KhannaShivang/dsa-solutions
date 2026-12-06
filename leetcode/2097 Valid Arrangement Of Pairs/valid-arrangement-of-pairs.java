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
4        HashMap<Integer,Queue<Integer>>graph=new HashMap<>();
5        HashMap<Integer,Integer>degree=new HashMap<>();
6        for(int i=0;i<n;i++){
7            int start=pairs[i][0];
8            int end=pairs[i][1];
9            graph.computeIfAbsent(start,x->new LinkedList<>()).add(end);
10            degree.put(end,degree.getOrDefault(end,0)-1);
11            degree.put(start,degree.getOrDefault(start,0)+1);
12        }
13        int start=pairs[0][0];
14        for(int key:degree.keySet()){
15            if(degree.get(key)==1){
16                start=key;
17                break;
18            }
19        }
20        List<Integer>eulerPath=new ArrayList<>();
21        Stack<Integer>stack=new Stack<>();
22        stack.push(start);
23        while(!stack.isEmpty()){
24            int curr=stack.peek();
25            if(graph.containsKey(curr)&&graph.get(curr).size()>0){
26                int next=graph.get(curr).poll();
27                stack.push(next);
28            }
29            else{
30                eulerPath.add(stack.pop());
31            }
32        }
33        int[][]res=new int[n][2];
34        int idx=0;
35        for(int i=eulerPath.size()-1;i>0;i--){
36            res[idx][0]=eulerPath.get(i);
37            res[idx++][1]=eulerPath.get(i-1);
38        }
39        return res;
40    }
41}
42
