package DSA.Generics;

public class GenMain
{
        static void main(String[] args) {
        Box<Integer> Box=new Box<Integer>(10);
        int value=Box.get();
        System.out.println(value);

        /*Box<String> BoxString=new Box<>("Shreyas");
        String name=Box.get();
        System.out.println(name);*/

        Box<String> StringBox=new Box<String>("Shreyas");
        System.out.println(StringBox.get());

        System.out.println();

        Pair<String, Integer> testPair = new Pair<String,Integer>("Shreyas", 10);
        System.out.println(testPair.getKey()); 
    }    
}
