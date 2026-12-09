// Last updated: 09/12/2026, 10:08:21
1class Solution {
2    public int search(int[] nums, int target) {
3        int l =0,r=nums.length-1;
4        while(l<=r){
5            int mid =l+(r-l)/2;
6            if(nums[mid] == target){
7                return mid;
8            }
9            else if(nums[mid]>=nums[l]){
10                if(nums[l]<=target&&target<=nums[mid]){
11                    r = mid-1;
12                }
13                else{
14                    l = mid+1;
15                }
16            }
17            else {
18                if(nums[mid]<=target && target<=nums[r]){
19                    l=mid+1;
20                }
21                else{
22                    r = mid-1;
23                }
24            }
25
26        }
27        return -1;
28        
29    }
30}