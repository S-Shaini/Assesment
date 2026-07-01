package QueueAsLinkedListPkg;

public class QueueAsLinkedList {
        QueueNode front,rear;//Head and tail pointers
        public QueueAsLinkedList(){//constructor
            this.front = null;//initializes an empty queue
            this.rear = null;
        }
public void enqueue(int item) {
    QueueNode newNode = new QueueNode(item);
    if (rear == null) {
        rear = newNode;//newcode becomes the last code
        front = newNode;//newcode also becomes first code
        System.out.println(item + "is inserted to the queue");
    }
    else {
        rear.next = newNode;//link the current last node to the new node
        rear = newNode;//update the rear
        System.out.println(item + "is inserted to the queue.");
    }
        }
        public int dequeue(){
        if(front==null){
        System.out.println("The Queue is empty");
        return -1;
        }
        QueueNode temp = front;//temporarily stores current front node
        front = front.next;//move the front pointer to next code in line
        if(front == null){
        rear = null;
        }
            return temp.data;//return the data of the old front node that we removed
        }
}

