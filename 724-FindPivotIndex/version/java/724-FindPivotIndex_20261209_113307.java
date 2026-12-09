// Last updated: 09/12/2026, 11:33:07
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int total=0;
4        for(int i=0;i<nums.length;i++){
5            total+=nums[i];
6        }
7        int ls=0;
8        for(int i=0;i<nums.length;i++){
9            int rs=total-ls-nums[i];
10         if(ls==rs){
11            return i;
12        }
13        ls+=nums[i];
14        }
15        return -1;
16    }
17}