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
    public ListNode removeNodes(ListNode head) {
        Deque<ListNode> stack = new ArrayDeque<>();
        ListNode dummy = new ListNode();
        while (head != null) {
            if (!stack.isEmpty() && stack.peek().val < head.val) {
                stack.pop();
                continue;
            }
            stack.push(head);
            head = head.next;

        }

        while(!stack.isEmpty()) {
            ListNode top = stack.pop();
            top.next = dummy.next;
            dummy.next = top;
        }

        return dummy.next;
    }
}
