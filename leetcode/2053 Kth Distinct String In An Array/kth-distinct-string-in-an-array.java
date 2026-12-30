/**
 * Problem: 2053. Kth Distinct String in an Array
 * Difficulty: Easy
 * Language: Java
 * Runtime: 13
ms
 * Memory: 46.40
MB
 * LeetCode: https://leetcode.com/problems/kth-distinct-string-in-an-array/
 */

class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=arr.length;
        int[]keys=new int[n];
        for(int i=0;i<n;i++){
            int key=0;
            int pos=1;
            for(char ch:arr[i].toCharArray()){
                key=key*pos+ch-'a'+1;
                pos*=26;
            }
            keys[i]=key;
            map.put(key,map.getOrDefault(key,0)+1);
        }
        
        int idx=0;
        while(idx<n){
            if(map.get(keys[idx])==1){
                k--;
                if(k==0){
                    return arr[idx];
                }
            }
            idx++;
        }
        return "";
    }
}
