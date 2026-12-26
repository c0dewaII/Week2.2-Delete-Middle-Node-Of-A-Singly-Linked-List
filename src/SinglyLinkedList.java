/**
 * SinglyLinkedList.java
 *
 * Represents a singly linked list.
 * Your Name:        Buse Melek Yorulmaz
 * Your Student ID:  250444030
 * Your Date:        12.10.2026
 */
public class SinglyLinkedList {

    private Node head;

    public SinglyLinkedList() {
        head = null;
    }

    //adding a node to the end of the list
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    //displaying the linked list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    //deleting the middle node
    public void deleteMiddle() {
        if (head == null) {
            return;
        }

        //Step 1: counting total nodes
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        //list becomes empty if single node
        if (count == 1) {
            head = null;
            return;
        }

        //Step 2: finding the node just before the middle (index count / 2)
        int midIndex = count / 2;
        Node prev = head;
        for (int i = 0; i < midIndex - 1; i++) {
            prev = prev.next;
        }

        //unlinking the middle node
        prev.next = prev.next.next;
    }

    //getting the head
    public Node getHead() {
        return head;
    }
}
