
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */
class Solution {
    public int getDecimalValue(ListNode head) {
        ListNode temp = head;
        String op = "";

        while (temp != null) {
            op = op + String.valueOf(temp.val);
            temp = temp.next;
        }

        int decimal = 0;
        int n = op.length();

        for (int i = 0; i < n; i++) {
            if (op.charAt(i) == '1') {
                decimal += Math.pow(2, n - i - 1);
            }
        }

        return decimal;
    }
}
