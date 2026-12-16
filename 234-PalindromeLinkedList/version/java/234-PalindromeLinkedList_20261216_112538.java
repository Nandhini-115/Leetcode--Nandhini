// Last updated: 16/12/2026, 11:25:38
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public boolean isPalindrome(ListNode head) {
13        ListNode s=head;
14        ListNode f=head;
15        while(f!=null && f.next!=null){
16            s=s.next;
17            f=f.next.next;
18        }
19        ListNode prev=null;
20        ListNode curr=s;
21        while(curr!=null){
22            ListNode nextNode=curr.next;
23            curr.next=prev;
24            prev=curr;
25            curr=nextNode;
26        }
27        ListNode first=head;
28        ListNode sec=prev;
29        while(sec!=null){
30            if(first.val!=sec.val){
31            return false;
32            }
33            first=first.next;
34            sec=sec.next;
35        }
36        return true;
37    }
38}