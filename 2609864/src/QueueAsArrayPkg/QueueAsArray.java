package QueueAsArrayPkg;

public class QueueAsArray {//state of queue
    private int front;
    private int rear;
    private int noOfItems;
    private int maxSize;
    private int[] queueArray;//internal array to store elements

    public QueueAsArray(int size) {//initializes an empty queue with a user-defined
        this.front = 0;
        this.rear = -1;
        this.noOfItems = 0;
        this.maxSize = size;
        this.queueArray = new int[this.maxSize];
    }

    public boolean isEmpty() {//check whether the queue is empty
        if (front > rear) {
            return true;
        }
        return false;
    }

    public boolean isFull() {
        return noOfItems == maxSize;//prevents any item from being enqueued
    }

    public void enqueue(int item) {
        if (isFull()) {
            System.out.println("The Queue is full");
        } else {
            rear++;
            queueArray[rear] = item;
            noOfItems++;
            System.out.println(item + "is inserted to the queue");
        }
    }

    public int dequeue() {//remove and return to the front of the queue
        if (isEmpty()) {
            System.out.println("The Queue is empty");
            return -1;
        }
        noOfItems--;
        int deleteItem = queueArray[front];
        if (front > rear) {//checks whether the front is incremented
            front = 0;
            rear = -1;
        }
        return queueArray[front++];
    }
    public static void main(String[] args) {
        QueueAsArray queue = new QueueAsArray(7);
        queue.dequeue();//dequeue from an empty queue
        queue.enqueue(55);
        queue.enqueue(13);
        queue.enqueue(27);
        queue.enqueue(14);
        System.out.println("The item" + queue.dequeue() + "is successfully removed from the queue");
        System.out.println("The item" + queue.dequeue() + "is successfully removed from the queue");
        System.out.println("The item" + queue.dequeue() + "is successfully removed from the queue");
        System.out.println("The item" + queue.dequeue() + "is successfully removed from the queue");
        queue.enqueue(8);
    }
}




