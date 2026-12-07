// Last updated: 07/12/2026, 10:32:20
1class Solution {
2    public int climbStairs(int n) {
3      if(n==1|| n==2){
4        return n;
5      }
6      int a=1;
7      int b=2;
8      for(int i=3;i<=n;i++){
9        int c=a+b;
10        a=b;
11        b=c;
12      }
13      return b;
14    }
15 }