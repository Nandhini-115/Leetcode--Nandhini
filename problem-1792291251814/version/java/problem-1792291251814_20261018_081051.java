// Last updated: 18/10/2026, 08:10:51
1class Solution {
2    public int minDeletions(int[] nums) {
3        int d=0;
4        for(int i=0;i<nums.length-1;i++){
5            if(nums[i] == nums[i+1]){
6                d++;
7            } else{
8                d=d;
9        }
10        }
11        return d;
12    }
13}