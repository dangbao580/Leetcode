package Problem_2_add_two_number;

public class FirstResolve {
    public static void main(String[] args) {
        ListNode listNode = new ListNode(1);
        listNode.next = new ListNode(2);
        listNode.next.next = new ListNode(3);

        ListNode listNode1 = new ListNode(4);
        listNode1.next = new ListNode(5);
        listNode1.next.next = new ListNode(6);
        Solution solution = new Solution();
        solution.addTwoNumbers(listNode, listNode1);
    }
}
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int c = 0;
        while (l1.next != null || l2.next != null || c!=0) {
            int number = l1.val+l2.val;
            int x =(number)%10;
            if (number>10){
                c=1;
            }

        }

        return new ListNode();
    }
}
