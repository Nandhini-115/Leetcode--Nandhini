// Last updated: 08/12/2026, 13:56:11
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int sum=n*(n+1)/2;
5        int actual=0;
6        for(int i=0;i<nums.length;i++){
7            actual+=nums[i];
8        }
9        return sum-actual;
10    }
11}