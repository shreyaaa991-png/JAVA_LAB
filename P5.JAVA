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

        Node temp = head;
        Node swap = null;

        while (temp != null) {
            swap = temp.prev;
            temp.prev = temp.next;
            temp.next = swap;
            temp = temp.prev;
        }

        if (swap != null) {
            head = swap.prev;
        }

        temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();

        temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
    }
}