/**
 * SinglyLinkedList.java
 *
 * Represents a singly linked list.
 *
 * Your Name:        İbrahim Tunahan Çakmak
 * Your Student ID:  220446033
 * Your Date:        25.12.2026
 */
public class SinglyLinkedList {

    private Node head;

    public SinglyLinkedList() {
        head = null;
    }

    // Add a node to the end of the list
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

    // Display the linked list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    // Exercise 1: Find the middle node
    public Node findMiddle() {
        if (head == null) {
            return null;
        }

        // Step 1: Count total nodes
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        // Step 2: Traverse to count / 2
        int middleIndex = count / 2;
        current = head;
        for (int i = 0; i < middleIndex; i++) {
            current = current.next;
        }
        return current;
    }

    // Exercise 2: Delete the middle node
    public void deleteMiddle() {
        // Empty list
        if (head == null) {
            return;
        }

        // Only one node
        if (head.next == null) {
            head = null;
            return;
        }

        // Step 1: Count total nodes
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        // Step 2: Traverse to the node BEFORE the middle node
        int middleIndex = count / 2;
        current = head;
        for (int i = 0; i < middleIndex - 1; i++) {
            current = current.next;
        }

        // Step 3: Skip the middle node
        current.next = current.next.next;
    }

    public Node getHead() {
        return head;
    }
}
