// Last updated: 15/12/2026, 09:21:02
1class Solution {
2    public boolean checkIfExist(int[] arr) {
3        HashSet<Integer> s=new HashSet<>();
4        for(int num:arr){
5            if(s.contains(num*2) || (num%2==0 && s.contains(num/2))){
6                return true;
7            }
8            s.add(num);
9        }
10        return false;
11    }
12}