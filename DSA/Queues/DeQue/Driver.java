package DSA.Queues.DeQue;

public class Driver 
{
    public static void main(String[] args) 
    {
        DEQueArray deque = new DEQueArray(5);
        
        System.out.println("Insert rear");
        deque.insertRear(10);
        deque.insertRear(20);
        deque.insertRear(30);

        deque.display();
        System.out.println();

        System.out.println("Insert Front");
        deque.insertFront(5);
        deque.insertFront(2);

        deque.display();
        System.out.println();

        System.out.println("Delete front: " + deque.deleteFront());

        deque.display();
        System.out.println();
        
        System.out.println("Delete rear: " + deque.deleteRear());

        deque.display();
        System.out.println();

        System.out.println("Insert rear");
        deque.insertRear(40);

        deque.display();
        System.out.println();

        System.out.println("Insert Front");
        deque.insertFront(1); 
        
        deque.display();
        System.out.println();
    }    
}
