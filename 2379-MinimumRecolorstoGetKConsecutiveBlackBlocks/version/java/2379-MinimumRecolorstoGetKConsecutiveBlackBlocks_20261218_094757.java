// Last updated: 18/12/2026, 09:47:57
1class Solution {
2    public int minimumRecolors(String blocks, int k) {
3        int c=0;
4        for(int i=0;i<k;i++){
5            if(blocks.charAt(i)=='W'){
6                c++;
7            }
8        }
9        int min=c;
10        for(int i=k;i<blocks.length();i++){
11            if(blocks.charAt(i-k)=='W'){
12            c--;
13            }
14            if(blocks.charAt(i)=='W'){
15                c++;
16            }
17            min=Math.min(min,c);
18        }
19        return min;
20          
21    }
22}