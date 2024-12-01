package org.trinogin;

import java.util.List;

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        ListNode current = head;
        int length = 1;
        while (current.next != null) {
            current = current.next;
            length++;
        }
        current.next = head;
        k = k % length;
        int steps2NewHead = length - k;

        ListNode newEnd = head;
        for (int i = 1; i < steps2NewHead; i++) {
            newEnd = newEnd.next;
        }
        ListNode newHead = newEnd.next;
        newEnd.next = null;
        return newHead;
    }
}
