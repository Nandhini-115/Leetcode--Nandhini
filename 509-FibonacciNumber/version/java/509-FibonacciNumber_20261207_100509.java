// Last updated: 07/12/2026, 10:05:09
1class Solution {
2    public int fib(int n) {
3        
4        if(n==0||n==1){
5        return n;
6        }
7        return fib(n-1)+fib(n-2);
8        
9        
10    
11    }
12}