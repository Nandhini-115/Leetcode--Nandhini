// Last updated: 16/12/2026, 10:05:16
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
12    public ListNode middleNode(ListNode head) {
13        ListNode s=head;
14        ListNode f=head;
15        while(f!=null && f.next!=null){
16            s=s.next;
17            f=f.next.next;
18        }
19        return s;
20
21    }
22}