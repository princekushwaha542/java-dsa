class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; }
}

public class ReverseLinkedList {
    public static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node nextTemp = curr.next; 
            curr.next = prev;          
            prev = curr;               
            curr = nextTemp;           
        }
        return prev; 
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);

        head = reverse(head);
        while (head != null) {
            System.out.print(head.data + " -> "); // Output: 3 -> 2 -> 1 ->
            head = head.next;
        }
    }
}
