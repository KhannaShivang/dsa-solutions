/**
 * Problem: 2086. Minimum Number of Food Buckets to Feed the Hamsters
 * Difficulty: Medium
 * Language: Java
 * Runtime: 5
ms
 * Memory: 45.49
MB
 * LeetCode: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
 */

1class Solution {
2    public int minimumBuckets(String hamsters) {
3        int foodBuckets=0;
4        int lastBucketPlaced=-2;
5        int n=hamsters.length();
6        for(int i=0;i<n;i++){
7            if(hamsters.charAt(i)=='H'){
8                if(lastBucketPlaced+1==i)continue;
9                if(i!=n-1&&hamsters.charAt(i+1)=='.'){
10                    foodBuckets++;
11                    lastBucketPlaced=i+1;
12                }
13                else if(i!=0&&hamsters.charAt(i-1)=='.'){
14                    foodBuckets++;
15                    lastBucketPlaced=i-1;
16                }
17                else{
18                    return -1;
19                }
20            }
21        }
22        return foodBuckets;
23    }
24}
