// Last updated: 10/12/2026, 22:32:29
1class Solution {
2    public boolean isPalindrome(String s) {
3        s=s.toLowerCase();
4        int l=0, r=s.length()-1;
5        while(l<r){
6        if(!Character.isLetterOrDigit(s.charAt(l))){
7            l++;
8        }
9         else if(!Character.isLetterOrDigit(s.charAt(r))){
10            r--;
11         }
12         else{
13            if(s.charAt(l)!=s.charAt(r)){
14                return false;
15            }
16            l++;
17            r--;
18         }
19        }
20        return true;
21    }
22}