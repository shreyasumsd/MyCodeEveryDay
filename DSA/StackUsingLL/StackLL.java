package DSA.StackUsingLL;

public class StackLL 
{
    Node top;

    StackLL() //its a constructor class name with parenthesis
    {
        top = null;
    }
    
    //push
    public void push(int value)
    {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;

        System.out.println(value + " Pushed");
    }

    //pop
    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        int value = top.data;
        top = top.next;
        
        return value;
    }

    //peek
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;
    }

    //peekAtPosition
    //position starts from 1 (top = position 1)
    public int peekAtPosition(int position)
    {
        if(position <= 0)
        {
            System.out.println("Invalid position");
            return -1;
        }
        
        Node temp = top;
        int count = 1;
        while(temp != null && count < position)
        {
            temp = temp.next;
            count++;
        }

        if(temp == null)
        {
            System.out.println("Position dosnt exist");
            return -1;
        }
        return temp.data;
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return top == null;
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }
        
        System.out.println("top");

        Node temp = top;

        while(temp != null)
        {
            System.out.println("| " + temp.data);
            temp = temp.next;
        }
    }

    

    
}
