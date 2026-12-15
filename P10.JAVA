import java.util.Scanner;

class Node {
    int val;
    Node next, prev;

    Node(int val) {
        this.val = val;
    }
}

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int k = sc.nextInt();

        if (k < n) {
            Node temp = head;

            for (int i = 1; i < k; i++) {
                temp = temp.next;
            }

            Node newHead = temp.next;

            temp.next = null;
            newHead.prev = null;

            tail.next = head;
            head.prev = tail;

            head = newHead;
            tail = temp;
        }

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();

        temp = tail;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
    }
}