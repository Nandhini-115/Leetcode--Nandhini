// Last updated: 15/12/2026, 11:33:46
1class Solution {
2    public int arithmeticTriplets(int[] nums, int diff) {
3        int c=0;
4        for(int i=0;i<nums.length;i++){
5            for(int j=i+1;j<nums.length;j++){
6                for(int k=j+1;k<nums.length;k++){
7                    if(nums[j]-nums[i]==diff && nums[k]-nums[j]==diff){
8                        c++;
9                    }
10                }
11            }
12        }
13        return c;
14    }
15}