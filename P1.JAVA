class Node {
    Node next, prev;
}

public class Main {
    public static void main(String[] args) {

        // System.out.println("Hello, World!");

        Node head = null, prev = null;

        for (int i = 1; i <= 5; i++) {

            Node newNode = new Node();

            newNode.next = null;
            newNode.prev = null;

            if (head == null)
                head = newNode;

            newNode.prev = prev;
            prev.next = newNode;

            prev = newNode;
        }
    }
}