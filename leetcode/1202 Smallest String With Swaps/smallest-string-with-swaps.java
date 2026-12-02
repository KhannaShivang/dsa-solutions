/**
 * Problem: 1202. Smallest String With Swaps
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/smallest-string-with-swaps/
 */

class Solution {
    private int find(int u,int[]parent){
        if(parent[u]==u)return parent[u];
        return parent[u]=find(parent[u],parent);
    }
    private void union(int u,int v,int[]parent){
        int pu=find(u,parent);
        int pv=find(v,parent);
        if(pu!=pv){
            parent[pu]=pv;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int[]parent=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(List<Integer>pair:pairs){
            int u=pair.get(0);
            int v=pair.get(1);
            union(u,v,parent);
        }
        HashMap<Integer,List<Integer>>map=new HashMap<>();
        for(int i=0;i<n;i++){
            int pu=find(i,parent);
            map.putIfAbsent(pu,new ArrayList<>());
            map.get(pu).add(i);
        }
        char[]str=new char[n];
        for(List<Integer>list:map.values()){
            int[]freq=new int[26];
            for(int i:list){
                freq[s.charAt(i)-'a']++;
            }
            int idx=0;
            for(int i=0;i<26;i++){
                for(int j=0;j<freq[i];j++){
                    str[list.get(idx++)]=(char)(i+'a');
                }
            }
        }
        return new String(str);
    }
}
