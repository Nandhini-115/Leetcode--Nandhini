// Last updated: 08/12/2026, 11:58:27
1class Solution {
2    public int thirdMax(int[] nums) {
3        long f=Long.MIN_VALUE;
4        long s=Long.MIN_VALUE;
5        long t=Long.MIN_VALUE;
6        for(int i=0;i<nums.length;i++){
7            if(nums[i]==f || nums[i]==s || nums[i]==t){
8            continue;
9            }
10            if (nums[i] > f) {
11                t = s;
12                s = f;
13                f = nums[i];
14            }
15             else if( nums[i]>s){
16                t=s;
17                s=nums[i];
18            } else if(nums[i]>t)
19            t=nums[i];
20        }
21        if(t==Long.MIN_VALUE){
22        return (int) f;
23        }
24        return (int) t;
25    
26    }
27}