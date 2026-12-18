// Last updated: 18/12/2026, 09:15:26
1class Solution {
2    public int divisorSubstrings(int num, int k) {
3        String s=String.valueOf(num);
4        int c=0;
5        for(int i=0;i<=s.length()-k;i++){
6            int n=Integer.parseInt(s.substring(i,i+k));
7            if(n!=0 && num%n==0){
8                c++;
9            }
10        }
11        return c;
12    }
13}