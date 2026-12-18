// Last updated: 18/12/2026, 12:14:49
1class Solution {
2    public int busyStudent(int[] st, int[] et, int qt) {
3        int c=0;
4        for(int i=0;i<st.length;i++){
5            if(st[i]<=qt && et[i]>=qt){
6                c++;
7            }
8        }
9        return c;
10    }
11}