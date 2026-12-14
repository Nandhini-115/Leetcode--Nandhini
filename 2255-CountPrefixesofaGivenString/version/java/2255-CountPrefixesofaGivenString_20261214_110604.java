// Last updated: 14/12/2026, 11:06:04
1class Solution {
2    public int countPrefixes(String[] words, String s) {
3        int c=0;
4        for(int i=0;i<words.length;i++){
5            if(s.startsWith(words[i]))
6            c++;
7        }
8        return c;
9    }
10}