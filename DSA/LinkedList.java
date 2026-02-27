package DSA;
public class LinkedList {
    public static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode next = null;
        while(head != null) {
            next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
		ListNode obj;
		ListNode head = null;
		ListNode temp = null;
		for(int i:arr) {
		    obj = new ListNode(i);
		    if(head == null) {
		        head = obj;
		        temp = obj;
		    } else {
		        temp.next = obj;
		        temp = temp.next;
		    }
		}
		temp = reverse(head);
		while(temp!=null) {
		    System.out.println(temp.val);
		    temp=temp.next;
		}
    }
}
