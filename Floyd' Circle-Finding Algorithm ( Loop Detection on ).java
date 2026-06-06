import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class FloydCycleDetection {

    // Function to detect loop
    public static boolean hasLoop(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;          // move 1 step
            fast = fast.next.next;     // move 2 steps

            if (slow == fast) {
                return true;           // loop found
            }
        }
        return false;                  // no loop
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("Empty list, no loop.");
            return;
        }

        // Create linked list
        System.out.println("Enter node values:");
        Node head = new Node(sc.nextInt());
        Node temp = head;

        Node[] nodes = new Node[n];
        nodes[0] = head;

        for (int i = 1; i < n; i++) {
            Node newNode = new Node(sc.nextInt());
            temp.next = newNode;
            temp = newNode;
            nodes[i] = newNode;
        }

        // Ask user if they want to create loop
        System.out.print("Enter position to create loop (-1 for no loop): ");
        int pos = sc.nextInt();

        if (pos != -1 && pos < n) {
            temp.next = nodes[pos];  // create loop
        }

        // Check loop
        if (hasLoop(head)) {
            System.out.println("Loop detected in linked list.");
        } else {
            System.out.println("No loop detected.");
        }

        sc.close();
    }
}
