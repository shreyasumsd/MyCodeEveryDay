package DSA.Generics;

import java.util.*;

public class StackInArrayList<T>
{
    ArrayList<Integer> values;
    int size = 0;

    public StackInArrayList(int size)
    {
        this.size = size;
        values = new ArrayList<Integer>();
    }

    public void push(Integer data) 
    {
        if(this.values.size() == this.size)
        {
            System.out.println("Stack is full");
            return;
        }
        this.values.add(data);
    }

    public Integer pop()
    {
        if(this.values.size() == this.size)
        {
            System.out.println("Stack is full");
            return -1;
        }
        Integer value = this.values.removeLast();
        return value;
    }

    public Integer peek()
    {
        return this.values.getLast();
    }

    public boolean isEmpty()
    {
        return (this.values.removeLast() == 0);
    }

    public static void main(String[] args) 
    {
        StackInArrayList<Integer> myStack = new StackInArrayList<>(3);

        myStack.push(1);
        myStack.push(2);
        myStack.push(3);
        myStack.push(4);
        myStack.push(5);
    }
}

