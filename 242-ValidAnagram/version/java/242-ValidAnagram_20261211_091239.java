// Last updated: 11/12/2026, 09:12:39
1class Solution {      // Frequency Array
2    public boolean isAnagram(String s, String t) {
3        if(s.length()!=t.length()){
4            return false;
5        }
6        int[] c=new int[26];
7        for(int i=0;i<s.length();i++){
8            c[s.charAt(i)-'a']++;
9            c[t.charAt(i)-'a']--;
10        }
11        for(int i=0;i<26;i++){
12        if(c[i]!=0)
13        return false;
14        }
15        return true;
16    }
17}