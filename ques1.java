import java.util.Scanner;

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

    void display() {
        if (front > rear) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue q = new Queue();

        int n = 5;
        int[] elements = {10, 20, 30, 40, 50};

        for (int i = 0; i < n; i++) {
            q.enqueue(elements[i]);
        }

        q.display();
    }
}


output

Queue: 10 20 30 40 50
