// Last updated: 21/12/2026, 11:32:55
1class Solution {
2    public int arrayPairSum(int[] nums) {
3        Arrays.sort(nums);
4        int sum=0;
5        for(int i=0;i<nums.length;i=i+2){
6            sum+=nums[i];
7        }
8        return sum;
9    }
10}