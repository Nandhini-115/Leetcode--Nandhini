// Last updated: 10/12/2026, 11:34:12
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        int sum=0;
4        for(int i=0;i<arr.length;i++){
5            for(int j=i;j<arr.length;j++){
6                 if((j-i+1)%2!=0){
7                    for(int k=i;k<=j;k++){
8                        sum+=arr[k];
9                    }
10                 }
11            }
12        }
13        return sum;
14    }
15}