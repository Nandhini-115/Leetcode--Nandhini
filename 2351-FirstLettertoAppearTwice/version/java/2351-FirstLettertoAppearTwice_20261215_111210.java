// Last updated: 15/12/2026, 11:12:10
1class Solution {
2    public char repeatedCharacter(String s) {
3        HashSet<Character> str=new HashSet<>();
4        for(int i=0;i<s.length();i++){
5            if(str.contains(s.charAt(i))){
6                return s.charAt(i);
7            }
8            else{
9            str.add(s.charAt(i));
10            }
11        } 
12        return ' ';
13    }
14}