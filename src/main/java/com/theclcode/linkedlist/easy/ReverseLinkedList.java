package com.theclcode.linkedlist.easy;

// https://leetcode.com/problems/reverse-linked-list/submissions/1488751712/
public class ReverseLinkedList {

    static void main() {
        ListNode node = new ListNode(1);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(3);
        ListNode node4 = new ListNode(4);
        node.next = node2;
        node2.next = node3;
        node3.next = node4;

        ListNode trav = node;

        while(trav != null) {
            System.out.print(trav.val);
            trav = trav.next;
        }

        System.out.println();
        ListNode rev = reverseList(node);

        while(rev != null) {
            System.out.print(rev.val);
            rev = rev.next;
        }
    }

    private static ListNode reverseList(ListNode head) {
        ListNode prev=  null;
        ListNode curr = head;

        while(curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }

    private static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
