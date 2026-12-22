// Last updated: 22/12/2026, 21:27:19
1class Solution {
2    public int[] sortByBits(int[] arr) {
3        for(int i=0;i<arr.length;i++){
4            for(int j=i+1;j<arr.length;j++){
5                int a=Integer.bitCount(arr[i]);
6                int b=Integer.bitCount(arr[j]);
7                if(a>b || a==b && arr[i]>arr[j]){
8                    int temp=arr[i];
9                    arr[i]=arr[j];
10                    arr[j]=temp;
11                }
12            }
13        }
14        return arr;
15    }
16}