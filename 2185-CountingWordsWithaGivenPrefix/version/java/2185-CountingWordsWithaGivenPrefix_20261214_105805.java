// Last updated: 14/12/2026, 10:58:05
1class Solution {
2    public int prefixCount(String[] words, String pref) {
3        int c=0;
4        for(int i=0;i<words.length;i++){
5            if(words[i].startsWith(pref)){
6               c++;
7            }
8        }
9        return c;
10    }
11}