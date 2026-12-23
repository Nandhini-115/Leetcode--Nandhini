// Last updated: 23/12/2026, 10:28:37
1class Solution {
2    public String longestPalindrome(String s) {
3        String ans = "";
4
5        for(int i = 0; i < s.length(); i++) {
6            for(int j = i; j < s.length(); j++) {
7
8                int l = i;
9                int r = j;
10                boolean flag = true;
11
12                while(l < r) {
13                    if(s.charAt(l) != s.charAt(r)) {
14                        flag = false;
15                        break;
16                    }
17                    l++;
18                    r--;
19                }
20
21                if(flag && j-i+1 > ans.length()) {
22                    ans = s.substring(i, j+1);
23                }
24            }
25        }
26
27        return ans;
28    }
29}