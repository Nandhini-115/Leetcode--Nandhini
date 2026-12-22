// Last updated: 22/12/2026, 12:10:04
1
2class Solution {
3    public int[] relativeSortArray(int[] arr1, int[] arr2) {
4
5        int[] count = new int[1001];
6
7        for(int num : arr1) {
8            count[num]++;
9        }
10
11        int k = 0;
12
13        for(int num : arr2) {
14            while(count[num] > 0) {
15                arr1[k++] = num;
16                count[num]--;
17            }
18        }
19
20        for(int i = 0; i < count.length; i++) {
21            while(count[i] > 0) {
22                arr1[k++] = i;
23                count[i]--;
24            }
25        }
26
27        return arr1;
28    }
29}
30