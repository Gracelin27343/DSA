package DSA.List;

public class SinglyLinkedList {

    private Node head;

    private static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
        }
    }

    // Insert at the beginning  -> O(1)
    public void insertAtHead(int data) {
        Node node = new Node(data);
        node.next = head;
        head = node;
    }

    // Insert at the end  -> O(n)
    public void insertAtEnd(int data) {
        Node node = new Node(data);
        if (head == null) {
            head = node;
            return;
        }
        Node temp = head;//iteration
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = node;
    }

    // Print all elements
    public void printList() {
        Node temp = head;
        while (temp != null) {//traverse
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void insertAtPosition(int pos, int data) {
        if (pos == 0) { insertAtHead(data); return; }

        Node node = new Node(data);

        Node temp = head; //20

        for (int i = 0; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) throw new IndexOutOfBoundsException("Invalid position");

        node.next = temp.next;
        temp.next = node;
    }

    public void deleteByValue(int key) {
        if (head == null) return;

        // Case 1: head holds the value
        if (head.data == key) {
            head = head.next;
            return;
        }

        // Case 2: search for the node before the target
        Node prev = head; // 10
        while (prev.next != null && prev.next.data != key) {
            prev = prev.next;
        }

        // Case 3: unlink if found
        if (prev.next != null) {
            prev.next = prev.next.next;
        }
    }


    //To reverse a list
    public void reverseList(SinglyLinkedList list) {
        // Safety check in case a null list is passed
        if (list == null || list.head == null) return;

        Node prev = null;
        Node curr = list.head; // Access the Node inside the SinglyLinkedList object

        while (curr != null) {
            Node next = curr.next; // 1. save the rest of the list
            curr.next = prev;      // 2. reverse this node's pointer
            prev = curr;           // 3. move prev forward
            curr = next;           // 4. move curr forward
        }

        list.head = prev; // Update the passed list's head pointer
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtHead(5);
        list.printList();   // 10 -> 20 -> null

        list.insertAtPosition(1, 100);

        list.printList();

        list.deleteByValue(10);

        list.printList();

        list.reverseList(list);

        list.printList();
    }
}