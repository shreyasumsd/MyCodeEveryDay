package DSA.StackUsingLL;

public class MainMethod 
{
    public static void main(String[] args) 
    {
        StackLL stack = new StackLL();

        System.out.println("-----------");
        System.out.println("Initially");
        System.out.println("-----------");

        stack.display();

        System.out.println();

        System.out.println("isEmpty: " + stack.isEmpty());

        System.out.println("-----------");
        System.out.println("Push Ops");
        System.out.println("-----------");

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println();

        stack.display();

        System.out.println("-----------");
        System.out.println("Peek Ops");
        System.out.println("-----------");

        System.out.println("Top element: " + stack.peek());

        System.out.println("-----------");
        System.out.println("Peek by position Ops");
        System.out.println("-----------");

        System.out.println("Position 1: " + stack.peekAtPosition(1));
        System.out.println("Position 2: " + stack.peekAtPosition(2));
        System.out.println("Position 3: " + stack.peekAtPosition(3));
        System.out.println("Position 4: " + stack.peekAtPosition(4));
        System.out.println("Position 5: " + stack.peekAtPosition(5));
        System.out.println("Position 6: " + stack.peekAtPosition(6));

        System.out.println("-----------");
        System.out.println("Pop Ops");
        System.out.println("-----------");
        
        System.out.println("Popped element: " + stack.pop());

        System.out.println();

        stack.display();

        System.out.println("-----------");
        System.out.println("Top after pop");
        System.out.println("-----------");

        System.out.println("Top Element: " + stack.peek());

        System.out.println("-----------");
        System.out.println("Pop remaining elements");
        System.out.println("-----------");

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        System.out.println();

        stack.display();

        System.out.println();

        System.out.println("isEmpty: " + stack.isEmpty());

        System.out.println();

        System.out.println("Try one more pop");

        System.err.println(stack.pop());

        System.out.println();

        System.out.println("try peek on empty stack");

        System.out.println(stack.peek());

        System.out.println();
    }
}
