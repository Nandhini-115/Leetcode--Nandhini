// Last updated: 16/12/2026, 09:11:03
1class Solution {
2    public int[] sortedSquares(int[] nums) {
3       int[] sq=new int[nums.length];
4       for(int i=0;i<nums.length;i++){
5          sq[i]=nums[i]*nums[i];
6       }
7          Arrays.sort(sq);
8       
9       return sq;
10    }
11}