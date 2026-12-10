// Last updated: 10/12/2026, 21:06:36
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
12    public ListNode reverseList(ListNode head) {
13        ListNode p=null;
14        ListNode n=null;
15        ListNode c=head;
16        while(c!=null){
17            n=c.next;
18            c.next=p;
19            p=c;
20            c=n;
21        }
22        return p;
23
24    }
25}