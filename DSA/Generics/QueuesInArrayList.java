package DSA.Generics;

import java.util.*;

public class QueuesInArrayList
{
    ArrayList<Integer> values;
    int size = 0;

    public QueuesInArrayList(int size)
    {
        this.size = size;
        values = new ArrayList<Integer>();
    }

    public void enqueue(Integer data)
    {
        if (values.size() == size)
        {
            System.out.println("Queue is Full");
            return;
        }

        values.add(data);
    }

    public Integer dequeue()
    {
        if (values.isEmpty())
        {
            System.out.println("Queue is Empty");
            return null;
        }

        return values.remove(0);
    }

    public Integer peek()
    {
        if (values.isEmpty())
        {
            return null;
        }

        return values.get(0);
    }

    public boolean isEmpty()
    {
        return values.isEmpty();
    }

    public void display()
    {
        System.out.println(values);
    }

    public static void main(String[] args)
    {
        QueuesInArrayList queue = new QueuesInArrayList(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        queue.display();
        System.out.println("Removed: " + queue.dequeue());

        queue.display();
        System.out.println("Front: " + queue.peek());
    }
}        