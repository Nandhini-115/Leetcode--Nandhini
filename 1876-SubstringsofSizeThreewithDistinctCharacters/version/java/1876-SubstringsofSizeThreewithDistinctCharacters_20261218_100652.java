// Last updated: 18/12/2026, 10:06:52
1class Solution {
2    public int countGoodSubstrings(String s) {
3        int ct=0;
4        for(int i=0;i<=s.length()-3;i++){
5            char a=s.charAt(i);
6            char b=s.charAt(i+1);
7            char c=s.charAt(i+2);
8            if(a!=b && b!=c && a!=c)
9            ct++;
10        }
11        return ct;
12    }
13}