// Last updated: 22/12/2026, 16:21:23
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3        HashSet<Character> set=new HashSet<>();
4        int l=0,max=0;
5        for(int r=0;r<s.length();r++){
6            while(set.contains(s.charAt(r))){
7                set.remove(s.charAt(l));
8                l++;
9            }
10            set.add(s.charAt(r));
11            max=Math.max(max,r-l+1);
12        }
13        return max;
14    }
15}