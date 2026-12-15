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

        int t = sc.nextInt();

        Node left = head;
        Node right = tail;

        boolean found = false;

        while (left != null && right != null && left != right && left.prev != right) {
            int sum = left.val + right.val;

            if (sum == t) {
                System.out.println(left.val + " " + right.val);
                found = true;
                left = left.next;
                right = right.prev;
            } else if (sum < t) {
                left = left.next;
            } else {
                right = right.prev;
            }
        }

        if (!found) {
            System.out.println("-1");
        }
    }
}