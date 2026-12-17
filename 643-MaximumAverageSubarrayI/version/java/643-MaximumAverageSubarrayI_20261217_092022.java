// Last updated: 17/12/2026, 09:20:22
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3       int sum=0;
4       for(int i=0;i<k;i++){
5        sum+=nums[i];
6       }
7       int m=sum;
8       for(int i=k;i<nums.length;i++){
9        sum=sum-nums[i-k]+nums[i];
10         m=Math.max(m,sum);
11       }
12     
13       return (double) m/k;
14    }
15}