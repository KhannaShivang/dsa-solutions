/**
 * Problem: 1992. Find All Groups of Farmland
 * Difficulty: Medium
 * Language: Java
 * Runtime: 5
ms
 * Memory: 93.15
MB
 * LeetCode: https://leetcode.com/problems/find-all-groups-of-farmland/
 */

class Solution {
    private int[]dfs(int row,int col,int[][]land){
        int row2=row;
        int col2=col;
        for(int i=row;i<land.length;i++){
            if(land[i][col]==0)break;
            row2=i;
        }
        for(int j=col;j<land[0].length;j++){
            if(land[row][j]==0)break;
            col2=j;
        }
        for(int i=row;i<=row2;i++){
            for(int j=col;j<=col2;j++){
                land[i][j]=0;
            }
        }
        return new int[]{row,col,row2,col2};

    }
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        List<int[]>groups=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    int[]group=dfs(i,j,land);
                    groups.add(group);
                }
            }
        }
        int size=groups.size();
        int[][]res=new int[size][4];
        for(int i=0;i<size;i++){
            res[i]=groups.get(i);
        }
        return res;
    }
}
