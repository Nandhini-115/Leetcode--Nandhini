// Last updated: 22/12/2026, 12:09:41
1
2class Solution {
3    public int[] relativeSortArray(int[] arr1, int[] arr2) {
4
5        List<Integer> res = new ArrayList<>();
6
7        for(int i = 0; i < arr2.length; i++) {
8            for(int j = 0; j < arr1.length; j++) {
9                if(arr1[j] == arr2[i]) {
10                    res.add(arr1[j]);
11                }
12            }
13        }
14
15        Arrays.sort(arr1);
16
17        for(int i = 0; i < arr1.length; i++) {
18            if(!contains(arr2, arr1[i])) {
19                res.add(arr1[i]);
20            }
21        }
22
23        int[] ans = new int[res.size()];
24
25        for(int i = 0; i < res.size(); i++) {
26            ans[i] = res.get(i);
27        }
28
29        return ans;
30    }
31
32    public boolean contains(int[] arr, int num) {
33        for(int x : arr) {
34            if(x == num) {
35                return true;
36            }
37        }
38        return false;
39    }
40}
41