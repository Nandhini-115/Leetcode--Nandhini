// Last updated: 08/12/2026, 14:29:20
1class Solution {               // three pointers
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3        int i=m-1;
4        int j=n-1;
5        int k=n+m-1;
6        while(j>=0){
7            if(i>=0 && nums1[i]>nums2[j]){
8                nums1[k]=nums1[i];
9                i--;
10            } else{
11                nums1[k]=nums2[j];
12                j--;
13            }
14            k--;
15        }
16    }
17}