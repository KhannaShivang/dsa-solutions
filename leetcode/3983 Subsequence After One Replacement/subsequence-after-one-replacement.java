/**
 * Problem: 3983. Subsequence After One Replacement
 * Difficulty: Medium
 * Language: Java
 * Runtime: 11
ms
 * Memory: 48.98
MB
 * LeetCode: https://leetcode.com/problems/subsequence-after-one-replacement/
 */

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        char[]str=s.toCharArray();
        char[]tar=t.toCharArray();
        int m=str.length;
        int n=tar.length;
        if(m>n)return false;
        if(m==1)return true;
        int[]left=new int[m];
        Arrays.fill(left,n);
        int idx1=0;
        int idx2=0;
        while(idx1<m&&idx2<n){
            if((m-idx1)>n-idx2)break;
            if(str[idx1]==tar[idx2]){
                left[idx1]=idx2;
                idx1++;
                idx2++;
            }
            else{
                idx2++;
            }
        }
        int[]right=new int[m];
        Arrays.fill(right,-1);
        idx1=m-1;
        idx2=n-1;
        while(idx1>=0&&idx2>=0){
            if(idx1>idx2)break;
            if(str[idx1]==tar[idx2]){
                right[idx1]=idx2;
                idx1--;
                idx2--;
            }
            else idx2--;
        }
        if(right[1]>=1||left[m-2]<n-1)return true;
        for(int i=1;i<m-1;i++){
            if(left[i-1]<right[i+1]-1)return true;
        }
        return false;
    }
}
