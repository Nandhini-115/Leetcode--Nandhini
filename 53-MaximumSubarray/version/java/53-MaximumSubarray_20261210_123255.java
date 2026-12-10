// Last updated: 10/12/2026, 12:32:55
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int sum=0,max=Integer.MIN_VALUE;
4        for(int i=0;i<nums.length;i++){
5                sum+=nums[i];
6                 max=Math.max(max,sum);
7            
8            if(sum<0){
9                sum=0;
10            }
11        }
12        return max;
13    }
14}