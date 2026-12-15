// Last updated: 15/12/2026, 12:03:12
1class Solution {
2    public int distinctAverages(int[] nums) {
3       Arrays.sort(nums);
4        HashSet<Double> s=new HashSet<>();
5        int i=0;
6        int j=nums.length-1;
7        while(i<j){
8            double avg=(nums[i]+nums[j])/2.0;
9            s.add(avg);
10            i++;
11            j--;
12        }
13        return s.size();
14    }
15}