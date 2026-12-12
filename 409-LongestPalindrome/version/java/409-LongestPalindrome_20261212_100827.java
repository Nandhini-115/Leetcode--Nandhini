// Last updated: 12/12/2026, 10:08:27
1class Solution {
2    public int longestPalindrome(String s) {
3        int[] c=new int[128];
4        for(char ch: s.toCharArray()){
5            c[ch]++;
6        }
7        int sum=0;
8        boolean odd=false;
9        for(int i=0;i<128;i++){
10            if(c[i]%2==0){
11                sum+=c[i];
12            } else{
13                sum+=c[i]-1;
14                odd=true;
15            }
16        }
17            if(odd)
18            sum++;
19        
20        return sum;
21    }
22}