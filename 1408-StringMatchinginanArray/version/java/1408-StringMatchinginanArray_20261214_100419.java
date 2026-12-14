// Last updated: 14/12/2026, 10:04:19
1class Solution {
2    public List<String> stringMatching(String[] w) {
3       List<String> l=new ArrayList<>();
4       for(int i=0;i<w.length;i++){
5        for(int j=0;j<w.length;j++){
6            if(i!=j && w[j].contains(w[i])){
7                l.add(w[i]);
8                break;
9            }
10        }
11       }
12       return l; 
13    }
14}