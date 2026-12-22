// Last updated: 22/12/2026, 11:26:16
1class Solution {
2    public int largestPerimeter(int[] nums) {
3        Arrays.sort(nums);
4            for(int i=nums.length-1;i>=2;i--){
5                if(nums[i-2]+nums[i-1]>nums[i]){
6                    return nums[i-2]+nums[i-1]+nums[i];
7                }
8            }
9           return 0;
10    }
11}