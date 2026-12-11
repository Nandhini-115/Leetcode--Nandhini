// Last updated: 11/12/2026, 12:34:16
1class Solution {
2    public String longestCommonPrefix(String[] s) {
3        String res="";
4        for(int i=0;i<s[0].length();i++){
5            char ch=s[0].charAt(i);
6            for(int j=1;j<s.length;j++){
7               if (i>=s[j].length()||s[j].charAt(i)!=ch)
8               return res;
9            }
10            res+=ch;
11        }
12        return res;
13    }
14}