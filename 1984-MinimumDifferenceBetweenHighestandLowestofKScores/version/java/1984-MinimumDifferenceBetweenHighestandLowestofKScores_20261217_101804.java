// Last updated: 17/12/2026, 10:18:04
1class Solution {
2    public int minimumDifference(int[] nums, int k) {
3        if(k==1){
4            return 0;
5        }
6        Arrays.sort(nums);
7        int min=Integer.MAX_VALUE;
8        for(int i=0;i<=nums.length-k;i++){
9            int diff=nums[i+k-1]-nums[i];
10            min=Math.min(min,diff);
11        }
12        return min;
13    }
14}