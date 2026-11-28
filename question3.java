class Queue {
    int[] queue = new int[100];
    int front = 0, rear = -1;

    void enqueue(int value) {
        if (rear == queue.length - 1) {
            System.out.println("Queue Overflow");
        } else {
            queue[++rear] = value;
        }
    }

    void displayFront() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Front Element: " + queue[front]);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Queue q = new Queue();

        q.enqueue(15);
        q.enqueue(25);
        q.enqueue(35);
        q.enqueue(45);
        q.enqueue(55);

        q.displayFront();
    }
}

output 
  Front Element: 15

ou
