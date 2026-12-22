// Last updated: 22/12/2026, 14:26:09
1class Solution {
2    public int[] relativeSortArray(int[] arr1, int[] arr2) {
3        int[] c=new int[1001];
4        for(int num:arr1){
5            c[num]++;
6        }
7        int k=0;
8        for(int num: arr2){
9            while(c[num]>0){
10               arr1[k++]=num;
11               c[num]--;
12            }
13        }
14        for(int i=0;i<c.length;i++){
15            while(c[i]>0){
16                arr1[k++]=i;
17                c[i]--;
18            }
19        }
20        return arr1;
21    }
22}