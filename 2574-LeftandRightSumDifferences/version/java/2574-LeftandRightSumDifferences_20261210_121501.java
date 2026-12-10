// Last updated: 10/12/2026, 12:15:01
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int total=0;
4        int n=nums.length;
5        int[] ans=new int[n];
6        for(int i=0;i<n;i++){
7            total+=nums[i];
8        }
9        int l=0;
10        for(int i=0;i<n;i++){
11            int r=total-l-nums[i];
12        
13        ans[i]=Math.abs(l-r);
14        l+=nums[i];
15        }
16        return ans;
17    }
18}