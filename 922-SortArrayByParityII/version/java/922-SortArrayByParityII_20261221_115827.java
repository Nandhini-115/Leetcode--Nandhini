// Last updated: 21/12/2026, 11:58:27
1class Solution {
2    public int[] sortArrayByParityII(int[] nums) {
3       int[] res=new int[nums.length];
4       int e=0,o=1;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]%2==0){
7                res[e]=nums[i];
8                e+=2;
9            }
10            else{
11                res[o]=nums[i];
12                o+=2;
13            }
14        }
15        return res;
16    }
17}