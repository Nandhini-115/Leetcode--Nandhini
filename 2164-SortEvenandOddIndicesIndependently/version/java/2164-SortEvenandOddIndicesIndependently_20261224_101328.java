// Last updated: 24/12/2026, 10:13:28
1class Solution {
2    public int[] sortEvenOdd(int[] nums) {
3        List<Integer> e=new ArrayList<>();
4        List<Integer> o=new ArrayList<>();
5        for(int i=0;i<nums.length;i++){
6            if(i%2==0){
7                e.add(nums[i]);
8            } else{
9                o.add(nums[i]);
10            }
11        }
12        Collections.sort(e);
13        Collections.sort(o,Collections.reverseOrder());
14        int a=0,b=0;
15        for(int i=0;i<nums.length;i++){
16           if(i%2==0){
17            nums[i]=e.get(a++);
18           } else{
19            nums[i]=o.get(b++);
20           }
21        }
22        return nums;
23    }
24}