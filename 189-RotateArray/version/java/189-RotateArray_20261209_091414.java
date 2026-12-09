// Last updated: 09/12/2026, 09:14:14
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n=nums.length;
4        k=k%n;
5        int[] temp=new int[n];
6        for(int i=0;i<n;i++){
7            temp[(i+k)%n]=nums[i];
8        }
9        for(int i=0;i<n;i++){
10            nums[i]=temp[i];
11        }
12    }
13}