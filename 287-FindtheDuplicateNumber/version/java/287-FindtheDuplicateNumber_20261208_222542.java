// Last updated: 08/12/2026, 22:25:42
1class Solution {
2    public int findDuplicate(int[] nums) {
3      Set<Integer> s=new HashSet<>();
4      for(int i=0;i<nums.length;i++){
5        if(s.contains(nums[i])){
6            return nums[i];
7        }
8        s.add(nums[i]);
9      }
10      return -1;
11    }
12}