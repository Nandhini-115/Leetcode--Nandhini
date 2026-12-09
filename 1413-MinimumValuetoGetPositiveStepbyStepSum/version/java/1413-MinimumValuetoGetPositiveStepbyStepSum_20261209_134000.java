// Last updated: 09/12/2026, 13:40:00
1class Solution {
2    public int minStartValue(int[] nums) {
3        int sv=0,sum=0;
4        for(int i=0;i<nums.length;i++){
5            sum+=nums[i];
6            
7        if(sum<sv){
8            sv=sum;
9        }
10        }
11        
12        return 1-sv;
13    }
14}