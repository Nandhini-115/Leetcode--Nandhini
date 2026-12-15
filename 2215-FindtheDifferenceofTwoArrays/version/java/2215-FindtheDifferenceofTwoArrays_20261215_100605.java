// Last updated: 15/12/2026, 10:06:05
1
2class Solution {
3    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
4
5        List<List<Integer>> l = new ArrayList<>();
6
7        List<Integer> l1 = new ArrayList<>();
8        List<Integer> l2 = new ArrayList<>();
9
10        for(int i = 0; i < nums1.length; i++) {
11            boolean found = false;
12
13            for(int j = 0; j < nums2.length; j++) {
14                if(nums1[i] == nums2[j]) {
15                    found = true;
16                    break;
17                }
18            }
19
20            if(!found && !l1.contains(nums1[i])) {
21                l1.add(nums1[i]);
22            }
23        }
24
25        for(int i = 0; i < nums2.length; i++) {
26            boolean found = false;
27
28            for(int j = 0; j < nums1.length; j++) {
29                if(nums2[i] == nums1[j]) {
30                    found = true;
31                    break;
32                }
33            }
34
35            if(!found && !l2.contains(nums2[i])) {
36                l2.add(nums2[i]);
37            }
38        }
39
40        l.add(l1);
41        l.add(l2);
42
43        return l;
44    }
45}
46