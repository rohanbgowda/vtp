public class ReorderCustomerDeliveryRoute {
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }
    static Node reorderList(Node head){
        if (head == null || head.next == null) return head;
        Node slow = head, fast = head;
        while (fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node prev = null, curr = slow.next;
        slow.next = null;
        while (curr != null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node first = head, second = prev;
        while (second != null){
            Node n1 = first.next, n2 = second.next;
            first.next = second;
            second.next = n1;
            first = n1;
            second = n2;
        }
        return head;
    }
    static void printlist(Node head) {
        Node curr = head;
        while (curr != null){
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(45);
        head.next.next.next.next = new Node(55);
        System.out.println("Original List:");
        printlist(head);
        reorderList(head);
        System.out.println("Interleaved Delivery route:");
        printlist(head);
    }
}
