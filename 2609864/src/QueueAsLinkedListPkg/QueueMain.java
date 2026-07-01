package QueueAsLinkedListPkg;

public class QueueMain {
    public static void main(String[] args) {
        QueueAsLinkedList queueLL = new QueueAsLinkedList();//Instantiates a new,empty linked list queue named 'queueLL'
        queueLL.enqueue(10);
        queueLL.enqueue(20);
        queueLL.enqueue(30);
        queueLL.enqueue(40);
        System.out.println("The item"+queueLL.dequeue()+ "is successfully removed from the queue");
        System.out.println("The item"+queueLL.dequeue()+ "is successfully removed from the queue");
    }
}
