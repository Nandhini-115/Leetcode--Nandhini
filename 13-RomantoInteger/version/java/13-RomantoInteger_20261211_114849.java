// Last updated: 11/12/2026, 11:48:49
1class Solution {
2    public int romanToInt(String s) {
3        HashMap<Character, Integer> map=new HashMap<>();
4        map.put('I',1);
5        map.put('V',5);
6        map.put('X',10);
7        map.put('L',50);
8        map.put('C',100);
9        map.put('D',500);
10        map.put('M',1000);
11        int sum=0;
12        for(int i=0;i<s.length();i++){
13            int curr=map.get(s.charAt(i));
14        if (i<s.length()-1&&curr<map.get(s.charAt(i+1)))
15        sum-=curr;
16        else
17        sum+=curr;
18        }
19        return sum;
20    }
21}