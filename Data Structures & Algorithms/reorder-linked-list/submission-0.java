/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
        if(head == null || head.next == null)
            return;
        ListNode prevOfMid = null;
        ListNode slow = head;
        ListNode fast = head;
        while(slow != null && fast != null){
            prevOfMid = slow;
            slow = slow.next;
            if(fast.next == null){
                fast = fast.next;
            }else{
                fast = fast.next.next;
            }
        }
        prevOfMid.next =null;
        ListNode revHead = reverseList(slow);
        

        ListNode l1 = head;
        ListNode l2 = revHead;
        ListNode mh = mergeTwoLists(head,revHead);
        head = mh;

    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode finalListHead = new ListNode(0);
        ListNode prevNode = finalListHead;

        while(list1 != null && list2 != null){
            prevNode.next = list1;
            list1 = list1.next;
            prevNode = prevNode.next;

            prevNode.next = list2;
            list2 = list2.next;
            prevNode = prevNode.next;
        }
        if(list1 != null)
            prevNode.next = list1;
        return finalListHead.next;
    }
    public ListNode reverseList(ListNode head){
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null){
            ListNode temp = curr;
            curr = curr.next;
            temp.next = prev;
            prev = temp;
        }
        return prev;
    }
}
