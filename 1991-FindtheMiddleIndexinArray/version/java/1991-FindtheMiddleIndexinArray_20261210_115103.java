// Last updated: 10/12/2026, 11:51:03
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int total=0;
4        for(int i=0;i<nums.length;i++){
5            total+=nums[i];
6        }
7        int l=0;
8        for(int i=0;i<nums.length;i++){
9            int r=total-l-nums[i];
10            if(l==r){
11                return i;
12            }
13            l+=nums[i];
14        }
15        return -1;
16    }
17}