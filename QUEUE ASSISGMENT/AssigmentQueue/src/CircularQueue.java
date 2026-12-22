import java.util.Scanner;

public class CircularQueue {
    private int front, rear, counter;
    private int[] Queue;
    public CircularQueue(int capacity){
        Queue = new int[capacity];
    }
    public boolean isEmpty(){
        return counter == 0;
    }
    public boolean isFull(){
        return counter == Queue.length;
    }
    //search / returns position from front, -1 if not found
    public int search(int element){
        for (int i = 0; i < counter; i++)
            if (Queue[(front + i) % Queue.length] == element) return i + 1;
        return -1;
    }
    public void enqueue(int element){
        if (isFull()) System.out.println("Queue is full");
        else if (search(element) != -1) System.out.println("Duplicate not allowed");
        else {
            Queue[rear] = element;
            rear = (rear + 1) % Queue.length;
            counter++;
        }
    }
    public void dequeue(){
        if (isEmpty()) System.out.println("Queue is empty");
        else {
            System.out.println(Queue[front] + " removed");
            front = (front + 1) % Queue.length;
            counter--;
        }
    }
    public void Display(){
        if (isEmpty()) System.out.print("Queue is empty");
        for (int i = 0; i < counter; i++)
            System.out.print(Queue[(front + i) % Queue.length] + " ");
        System.out.println();
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int capacity = 0;
        while (capacity <= 0){
            System.out.print("Enter capacity: ");
            capacity = input.nextInt();
        }
        CircularQueue queue = new CircularQueue(capacity);

        while (true){
            System.out.print("\n1.Insert\n2.Delete\n3.Display\n4.Search\nChoice: ");
            int choice = input.nextInt();
            switch (choice){
                case 1:
                    System.out.print("Enter number: ");
                    queue.enqueue(input.nextInt());
                    break;
                case 2: queue.dequeue(); break;
                case 3: queue.Display(); break;
                case 4:
                    System.out.print("Enter number to search: ");
                    int position = queue.search(input.nextInt());
                    System.out.println(position == -1 ? "Not found" : "Found at position " + position);
                    break;
                default: System.out.println("Invalid choice");
            }
        }
    }
}