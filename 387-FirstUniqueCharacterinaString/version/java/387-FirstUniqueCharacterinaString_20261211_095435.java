// Last updated: 11/12/2026, 09:54:35
1class Solution {
2    public int firstUniqChar(String s) {
3        int[] c=new int[26];
4        for(int i=0;i<s.length();i++){
5          c[s.charAt(i)-'a']++;
6        }
7        for(int i=0;i<s.length();i++){
8            if(c[s.charAt(i)-'a']==1)
9            return i;
10        
11        }
12        return -1;
13    }
14}