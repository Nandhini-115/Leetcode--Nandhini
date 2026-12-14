// Last updated: 14/12/2026, 14:13:24
1class Solution {
2    public boolean hasAllCodes(String s, int k) {
3      Set<String> set=new HashSet<>();
4      for(int i=0;i<=s.length()-k;i++){
5        String sub =s.substring(i,i+k);
6         set.add(sub);
7        
8      }
9      return set.size()==(1<<k);
10    }
11}