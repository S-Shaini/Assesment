package QueueAsLinkedListPkg;

public class QueueNode {
        int data;
        QueueNode next;//reference for next node in the queue
        QueueNode(int d){ //constructor
            this.data = d;//assigning d to the the data field
            this.next = null;//explicitly sets the next reference to null
        }
    }

