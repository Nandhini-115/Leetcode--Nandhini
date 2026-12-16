// Last updated: 16/12/2026, 20:05:33
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        HashSet<Integer> s=new HashSet<>();
4       for(int num: nums1){
5        s.add(num);
6       }
7        HashSet<Integer> res=new HashSet<>();
8        for(int num: nums2){
9            if(s.contains(num))
10            res.add(num);
11        }
12        int[] arr=new int[res.size()];
13        int i=0;
14        for(int num:res){
15        arr[i]=num;
16        i++;
17        }
18        return arr;
19    }
20}