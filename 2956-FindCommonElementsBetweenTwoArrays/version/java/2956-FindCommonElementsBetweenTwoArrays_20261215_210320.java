// Last updated: 15/12/2026, 21:03:20
1class Solution {
2    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
3       int c1=0,c2=0;
4       for(int i=0;i<nums1.length;i++){
5        for(int j=0;j<nums2.length;j++){
6            if(nums1[i]==nums2[j]){
7                c1++;
8                break;
9            }
10        }
11       }
12       for(int i=0;i<nums2.length;i++){
13        for(int j=0;j<nums1.length;j++){
14            if(nums2[i]==nums1[j]){
15                c2++;
16                break;
17            }
18        }
19       }
20       return new int[]{c1,c2};
21    }
22}