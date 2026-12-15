// Last updated: 15/12/2026, 09:37:42
1class Solution {
2    public int sumOfUnique(int[] nums) {
3        HashSet<Integer> s=new HashSet<>();
4        HashSet<Integer> duplicate = new HashSet<>();
5        int sum=0;
6        for(int i = 0; i < nums.length; i++) {
7            if(s.contains(nums[i])) {
8                if(!duplicate.contains(nums[i])) {
9                    sum -= nums[i];
10                    duplicate.add(nums[i]);
11                }
12            }
13            else{
14                sum+=nums[i];
15                s.add(nums[i]);
16            }
17            
18        }
19        return sum;
20    }
21}