// Last updated: 07/12/2026, 11:40:52
1class Solution {
2    public int maxProfit(int[] prices) {
3        int minPrice=prices[0];
4        int maxProfit=0;
5        for(int i=1;i<prices.length;i++){
6            if(prices[i]<minPrice){
7                minPrice=prices[i];
8            } else{
9                int profit=prices[i]-minPrice;
10                if(profit>maxProfit){
11                    maxProfit=profit;
12                }
13            }
14
15        }
16        return maxProfit;
17    }
18}