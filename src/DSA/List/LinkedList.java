package DSA.List;

public class LinkedList {
    public static void main(String[] args) {
        Node node1 = new Node(10);
        Node node2 = new Node(20);

        node1.next = node2;
        System.out.println(node1.value + " " + node1.next.value);
        // LinkedList x = new LinkedList();
    }
}

class LinkedLists {
    LinkedLists() {

    }
}

class Node {
    int value; // null
    Node next; // null
    Node(int value) {
        this.value = value;
    }
}
