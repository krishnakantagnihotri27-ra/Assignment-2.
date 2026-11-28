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

    void displayRear() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Rear Element: " + queue[rear]);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Queue q = new Queue();

        q.enqueue(5);
        q.enqueue(10);
        q.enqueue(15);
        q.enqueue(20);
        q.enqueue(25);

        q.displayRear();
    }
}

output
  Rear Element: 25
