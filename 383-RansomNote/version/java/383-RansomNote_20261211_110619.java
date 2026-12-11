// Last updated: 11/12/2026, 11:06:19
1class Solution {
2    public boolean canConstruct(String r, String m) {
3        int[] c=new int[26];
4        for(int i=0;i<m.length();i++){
5            c[m.charAt(i)-'a']++;
6        }
7        for(int i=0;i<r.length();i++){
8           char ch=r.charAt(i);
9            if(c[ch-'a']==0){
10                return false;
11            }
12            c[ch-'a']--;
13
14        }
15        return true;
16    }
17}