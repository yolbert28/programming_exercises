public class AddTwoNumbers {

  public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode dummyHead = new ListNode(0);
    ListNode current = dummyHead;
    int carry = 0;

    while (l1 != null || l2 != null || carry != 0) {
      int num1 = (l1 != null) ? l1.val : 0;
      int num2 = (l2 != null) ? l2.val : 0;

      int sum = carry + num1 + num2;

      carry = sum / 10;

      current.next = new ListNode(sum % 10);

      current = current.next;
      if (l1 != null) l1 = l1.next;
      if (l2 != null) l2 = l2.next;
    }

    return dummyHead.next;
  }

  public static void main(String[] args) {
    ListNode node = new ListNode(3);
    ListNode node1 = new ListNode(4, node);
    ListNode node2 = new ListNode(2, node1);

    ListNode node3 = new ListNode(4);
    ListNode node4 = new ListNode(6, node3);
    ListNode node5 = new ListNode(5, node4);

    ListNode result = addTwoNumbers(node2, node5);

    while (result != null) {
      System.out.print(result.val + (result.next != null ? " -> " : ""));
      result = result.next;
    }
  }
}
