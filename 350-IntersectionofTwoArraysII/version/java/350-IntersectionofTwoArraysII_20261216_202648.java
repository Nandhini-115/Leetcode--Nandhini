// Last updated: 16/12/2026, 20:26:48
1class Solution {
2    public int[] intersect(int[] nums1, int[] nums2) {
3       HashMap<Integer, Integer> s = new HashMap<>();
4       for(int num: nums1){
5        s.put(num, s.getOrDefault(num, 0) + 1);
6       }
7        ArrayList<Integer> res = new ArrayList<>();
8        for(int num: nums2){
9            if (s.containsKey(num) && s.get(num) > 0){
10            res.add(num);
11            s.put(num, s.get(num) - 1);
12            }
13        }
14        int[] arr=new int[res.size()];
15        int i=0;
16        for(int num:res){
17        arr[i]=num;
18        i++;
19        }
20        return arr;
21    }
22}