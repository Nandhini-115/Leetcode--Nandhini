// Last updated: 08/12/2026, 15:10:51
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        Set<Integer> s=new TreeSet<>();
4        for(int i=0;i<nums.length;i++){
5            s.add(nums[i]);
6        }
7            int i=0;
8            for(int num:s){
9                nums[i]=num;
10                i++;
11            }
12        return s.size();
13        
14        
15    }
16}