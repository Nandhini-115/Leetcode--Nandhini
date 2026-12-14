// Last updated: 14/12/2026, 12:21:28
1class Solution {
2    public int repeatedStringMatch(String a, String b) {
3       int c=1;
4       String s=a;
5       while(s.length()<b.length()){
6        s+=a;
7        c++;
8       }
9       if(s.contains(b)){
10        return c;
11       }
12        s+=a;
13        c++;
14       
15       if(s.contains(b)){
16        return c;
17       }
18      return -1;
19    }
20}