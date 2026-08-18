public class usingLinkedList {

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node front;
    Node rear;

    // Add element to the rear
    public void enqueue(int x) {

        Node newNode = new Node(x);

        // Queue is empty
        if (front == null) {
            front = newNode;
            rear = newNode;
            return;
        }

        // Queue is not empty
        rear.next = newNode;
        rear = newNode;
    }

    // Remove element from the front
    public int dequeue() {

        // Queue is empty
        if (front == null) {
            return -1;
        }

        int value = front.data;

        front = front.next;

        // Queue became empty
        if (front == null) {
            rear = null;
        }

        return value;
    }

    // See the front element
    public int peek() {

        if (front == null) {
            return -1;
        }

        return front.data;
    }

    // Check whether queue is empty
    public boolean isEmpty() {
        return front == null;
    }

    public void printQueue() {

        Node current = front;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        usingLinkedList q = new usingLinkedList();

        q.enqueue(3);
        q.enqueue(6);
        q.enqueue(9);

        q.printQueue();

        System.out.println("Removed: " + q.dequeue());

        q.printQueue();

        System.out.println("Front: " + q.peek());
    }
}