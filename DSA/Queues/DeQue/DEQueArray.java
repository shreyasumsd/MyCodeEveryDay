package DSA.Queues.DeQue;

public class DEQueArray 
{
    //step 1: create deque -- set variables
    int front;
    int rear;
    int size;
    int[] deque; 

    //step 2: constructor
    public DEQueArray(int size)
    {
        this.size = size;
        deque = new int[size];

        //initially
        front = -1;
        rear = -1;
    }

    //Insert from front
    public void insertFront(int value)
    {
        //step 1: check overflow
        if((front == 0 && rear == size -1) || front == rear +1)
        {
            System.out.println("Deque overflow");
            return;
        }

        //step 2: ifEmpty insert an element move rear and front
        if(front == -1)
        {
            front = rear = 0;
        }

        //step 3: circular movement
        else if(front == 0)
        {
            front = size - 1;
        }

        //step 4: Move Front 
        else
        {
            front--;
        }

        //step 5: insert an element
        deque[front] = value;
    }

    public void insertRear(int value)
    {
        //step 1: check overflow
        if((front == 0 && rear == size -1) || (front == rear + 1))
        {
            System.out.println("overflow");
            return;
        }

        //step 2: ifEmpty insert an element move rear and front
        if(front == -1)
        {
            front = rear = 0;
        }

        //step 3: circular movement
        else if(rear == size - 1)
        {
            rear = 0;
        }

        //step 4: Move Front 
        else
        {
            rear++;
        }

        //step 5: insert an element
        deque[rear] = value;
    }

    public int deleteRear()
    {
        //step 1: check underflow
        if(rear == -1)
        {
            System.out.println("underflow");
            return -1;
        }

        int value = deque[rear];

        //step 2: single element 
        if(front == rear)
        {
            front = rear = -1;
        }

        //step 3: circular movement
        else if(rear == 0)
        {
            rear = size -1;
        }

        //step 4: Move rear 
        else
        {
            rear--;
        }

        return value;
    }

    public int deleteFront()
    {
        //step 1: check underflow
        if(front == -1)
        {
            System.out.println("underflow");
            return -1;
        }

        int value = deque[front];

        //step 2: single element 
        if(front == rear)
        {
            front = rear = -1;
        }

        //step 3: circular movement
        else if(front == size -1)
        {
            front = 0;
        }

        //step 4: Move rear 
        else
        {
            front++;
        }

        return value;
    }

    //display
    public void display()
    {
        if(front == -1)
        {
            System.out.println("deque is empty");
            return;
        }

        System.out.println("Deque: ");

        int i = front; //initialize

        while (true) 
        {
            System.out.print(deque[i] + " ");
            
            if(i==rear)
            {
                break;
            }
            
            i = (i + 1) % size;

            System.out.println();
        }
    }
}
