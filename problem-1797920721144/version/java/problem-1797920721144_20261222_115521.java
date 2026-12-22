// Last updated: 22/12/2026, 11:55:21
1class Solution {
2    public int heightChecker(int[] h) {
3        int c=0;
4        int[] ex=h.clone();
5        Arrays.sort(ex);
6        for(int i=0;i<h.length;i++){
7               if(h[i]!=ex[i])
8               c++;
9        }
10        return c;
11    }
12}