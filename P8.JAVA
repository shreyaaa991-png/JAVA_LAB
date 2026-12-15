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

        Node left = head;
        Node right = tail;

        boolean palindrome = true;

        while (left != null && right != null && left != right && left.prev != right) {
            if (left.val != right.val) {
                palindrome = false;
                break;
            }

            left = left.next;
            right = right.prev;
        }

        if (palindrome) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}