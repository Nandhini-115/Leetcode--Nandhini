// Last updated: 24/12/2026, 11:24:58
1// class Solution {
2//     public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3//         int n=nums1.length;
4//         int m=nums2.length;
5//         int k=0;
6//         int[] arr=new int[n+m];
7//         for(int i=0;i<n;i++){
8//             arr[k++]=nums1[i];
9//         }
10//            for(int i=0;i<m;i++){
11//             arr[k++]=nums2[i];
12//         }
13//         Arrays.sort(arr);
14//         int len=arr.length;
15//         if(len%2==1){
16//             return arr[len/2];
17//         } else {
18//             return (arr[len/2-1]+arr[len/2])/2.0;
19//         }
20//     }
21// }
22
23class Solution {
24    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
25
26        if(nums1.length > nums2.length) {
27            return findMedianSortedArrays(nums2, nums1);
28        }
29
30        int n = nums1.length;
31        int m = nums2.length;
32
33        int low = 0;
34        int high = n;
35
36        while(low <= high) {
37
38            int cut1 = (low + high) / 2;
39            int cut2 = (n + m + 1) / 2 - cut1;
40
41            int l1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
42            int l2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
43
44            int r1 = (cut1 == n) ? Integer.MAX_VALUE : nums1[cut1];
45            int r2 = (cut2 == m) ? Integer.MAX_VALUE : nums2[cut2];
46
47            if(l1 <= r2 && l2 <= r1) {
48
49                if((n + m) % 2 == 0) {
50                    return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
51                }
52                else {
53                    return Math.max(l1, l2);
54                }
55            }
56
57            else if(l1 > r2) {
58                high = cut1 - 1;
59            }
60
61            else {
62                low = cut1 + 1;
63            }
64        }
65
66        return 0.0;
67    }
68}
69