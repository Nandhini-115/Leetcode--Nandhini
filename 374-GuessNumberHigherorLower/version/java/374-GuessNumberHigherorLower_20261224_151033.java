// Last updated: 24/12/2026, 15:10:33
1/** 
2 * Forward declaration of guess API.
3 * @param  num   your guess
4 * @return 	     -1 if num is higher than the picked number
5 *			      1 if num is lower than the picked number
6 *               otherwise return 0
7 * int guess(int num);
8 */
9
10public class Solution extends GuessGame {
11    public int guessNumber(int n) {
12       int l=1,r=n;
13       while(l<=r){
14        int mid=l+(r-l)/2;
15        int res=guess(mid);
16        if(res==0){
17            return mid;
18        } else if( res==-1){
19            r=mid-1;
20        } else{
21            l=mid+1;
22        }
23       }
24       return l;
25    }
26}