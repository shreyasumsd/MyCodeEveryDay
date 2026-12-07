package DSA.Queues.LinkedListQueues;

//queue implementation using linked list
    // insertion -- rear
    // deletion -- front
    //Time complexity 
    //enqueue -- O(1)
    //dequeue --  O(1)
    //peek -- O(1)
    //isEmpty -- O(1)
    //display -- O(1)

    //Space complexity: one node uses O(1) space
    //Therefore total space used is: O(n)

public class QueueLL 
{
    Node front;
    Node rear;

    QueueLL()
    {
        front = null;
        rear = null;
    }

    public boolean isEmpty()
    {
        return front == null;
    }

    //enqueue -- insert
    public void enqueue(int value)
    {
        //step 1: Create a node
        Node newNode  =  new Node(value);

        //step 2: check if isEmpty
        if(isEmpty())
        {
            front = newNode;
            rear = newNode;
        }

        //Step 3: Queue already has many node 
        else
        {
            //connect last node to new node 
            rear.next = newNode;

            //move rear 
            rear = newNode;

        }
        System.out.println(value + " Inserted");
        
    }

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }

        int value = front.data;

        //step 3: move front 
        front = front.next;

        //step4 : if Queue become empty then rear should also point to null
        if(front == null);  //queue is empty
        {
            rear = null; //to establish garbage collector
        }

        return value;
    }

    //peek() / front()
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return front.data;
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        Node temp = front;

        System.out.print("Front --> ");

        while (temp != null) 
        {
            System.out.print(temp.data);
            
            if(temp.next != null)
            {
                System.out.print(" --> ");
            }

            temp = temp.next;
        }

        System.out.print(" <-- Rear");

    }
}
