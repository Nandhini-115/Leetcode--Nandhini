// Last updated: 08/12/2026, 11:27:12
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int c=0,max=0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]==1){
6                c++;
7                max=Math.max(max,c);
8            }
9             else
10             c=0;
11        }
12        return max;
13
14   }
15}