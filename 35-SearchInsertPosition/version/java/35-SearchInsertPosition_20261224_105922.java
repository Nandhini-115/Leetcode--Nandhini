// Last updated: 24/12/2026, 10:59:22
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3      int l=0;
4      int r=nums.length-1;
5      while(l<=r){
6        int mid=(l+r)/2;
7        if(nums[mid]==target){
8            return mid;
9        } else if(nums[mid]<target){
10          l=mid+1;
11        } else{
12            r= mid-1;
13        }
14      }
15      return l;
16    }
17}