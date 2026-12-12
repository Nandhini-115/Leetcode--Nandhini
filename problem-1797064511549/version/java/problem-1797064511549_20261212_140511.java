// Last updated: 12/12/2026, 14:05:11
1
2class Solution {
3    public int maxRepeating(String sequence, String word) {
4        int c = 0;
5        String str=word;
6        while (sequence.contains(str)) {
7            c++;
8            str+=word;
9        }
10        return c;
11    }
12}
13