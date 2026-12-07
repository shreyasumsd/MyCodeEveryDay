package DSA.Queues.LinkedListQueues;

public class MainQLL  
{
     public static void main(String[] args) 
    {
        QueueLL queue = new QueueLL();

        System.out.println("---------");
        System.out.println("Initially");
        System.out.println("---------");

        queue.display();    

        System.out.println();

        System.out.println("isEmpty: " + queue.isEmpty());

        System.out.println("---------");
        System.out.println("Enqueue");
        System.out.println("---------");

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println();

        queue.display();
        System.out.println();

        System.out.println("Front element" + queue.peek());

        System.out.println();

        System.out.println("---------");
        System.out.println("Dequeue");
        System.out.println("---------");

        System.out.print(queue.dequeue());

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("-----------------------");

        System.out.println();

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        //after this queue becomes empty

        System.out.println();
        queue.display();

        System.out.println("isEmpty:" + queue.isEmpty());

        System.out.println();

        System.out.println("try one more dequeue");
        System.out.println(queue.dequeue()); //-1

        System.out.println();

        System.out.println("try peek");
        System.out.println(queue.peek()); //-1
    }
}
