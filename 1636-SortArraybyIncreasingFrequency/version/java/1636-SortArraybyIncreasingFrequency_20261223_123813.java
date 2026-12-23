// Last updated: 23/12/2026, 12:38:13
1class Solution {
2    public int[] frequencySort(int[] nums) {
3       HashMap<Integer, Integer> map=new HashMap<>();
4       for(int n:nums){
5        map.put(n,map.getOrDefault(n,0)+1);
6       }
7     
8      Integer[] arr = new Integer[nums.length];
9       for(int i=0;i<nums.length;i++){
10        arr[i]=nums[i];
11       }
12       Arrays.sort(arr,(a,b)->{
13        if(map.get(a) == map.get(b))
14                return b - a;
15            return map.get(a) - map.get(b);
16        });
17
18        for(int i=0;i<nums.length;i++){
19        nums[i]=arr[i];
20       }
21       return nums;
22       
23    }
24}