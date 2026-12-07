/**
 * Problem: 2086. Minimum Number of Food Buckets to Feed the Hamsters
 * Difficulty: Medium
 * Language: Java
 * Runtime: N/A
 * Memory: N/A
 * LeetCode: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
 */

class Solution {
    public int minimumBuckets(String hamsters) {
        int foodBuckets=0;
        int lastBucketPlaced=-2;
        int n=hamsters.length();
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H'){
                if(lastBucketPlaced+1==i)continue;
                if(i!=n-1&&hamsters.charAt(i+1)=='.'){
                    foodBuckets++;
                    lastBucketPlaced=i+1;
                }
                else if(i!=0&&hamsters.charAt(i-1)=='.'){
                    foodBuckets++;
                    lastBucketPlaced=i-1;
                }
                else{
                    return -1;
                }
            }
        }
        return foodBuckets;
    }
}
