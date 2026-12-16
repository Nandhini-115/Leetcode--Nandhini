// Last updated: 16/12/2026, 11:55:25
1class Solution {
2    public int[] sortArrayByParity(int[] nums) {
3        int[] arr=new int[nums.length];
4        int  idx=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]%2==0){
7                arr[idx]=nums[i];
8                idx++;
9            } 
10        } 
11            for(int i=0;i<nums.length;i++){
12            if(nums[i]%2!=0){
13                arr[idx]=nums[i];
14                idx++;
15            }
16            }
17        
18        return arr;
19
20    }
21}