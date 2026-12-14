// Last updated: 14/12/2026, 09:20:57
1class Solution {
2    public String gcdOfStrings(String str1, String str2) {
3       if(!(str1+str2).equals(str2+str1)){
4        return "";
5       }
6       int n=Math.min(str1.length(),str2.length());
7       for(int i=n;i>=1;i--){
8        if(str1.length()%i==0 && str2.length()%i==0){
9            return str1.substring(0,i);
10        }
11       }
12       return "";
13        
14    }
15}