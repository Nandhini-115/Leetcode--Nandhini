// Last updated: 08/12/2026, 12:33:40
1class Solution {                          // boolean
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        boolean[] arr=new boolean[nums.length+1];
4        List<Integer> res=new ArrayList<>();
5        for(int i=0;i<nums.length;i++){
6            arr[nums[i]]=true;
7        }
8         for(int i=1;i<=nums.length;i++){
9            if(arr[i]==false){
10            res.add(i);
11            }
12         }
13         return res;
14    }
15}