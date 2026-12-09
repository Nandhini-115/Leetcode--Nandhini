// Last updated: 09/12/2026, 12:01:54
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int h=0,sum=0;
4        for(int i=0;i<gain.length;i++){
5            sum+=gain[i];
6        if(sum>h){
7        h=sum;
8        }
9        }
10        return h;
11    }
12}