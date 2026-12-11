// Last updated: 11/12/2026, 14:57:15
1
2class Solution {
3    public int strStr(String haystack, String needle) {
4
5        int n = haystack.length();
6        int m = needle.length();
7
8        for (int i = 0; i <= n - m; i++) {
9
10            int j = 0;
11
12            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
13                j++;
14            }
15
16            if (j == m) {
17                return i;
18            }
19        }
20
21        return -1;
22    }
23}
24