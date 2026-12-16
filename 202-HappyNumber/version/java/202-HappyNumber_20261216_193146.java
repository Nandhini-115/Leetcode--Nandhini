// Last updated: 16/12/2026, 19:31:46
1class Solution {
2    public boolean isHappy(int n) {
3        HashSet<Integer> s=new HashSet<>();
4        while(n!=1){
5            if(s.contains(n)){
6            return false;
7            }
8            s.add(n);
9        int sum=0;
10        while(n>0){
11            int d=n%10;
12            sum+=d*d;
13            n/=10;
14        }
15       
16        n=sum;
17        }
18        return true;
19    }
20}