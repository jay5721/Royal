
import java.util.*;

public class StackDemo {

    public static void main(String args[]) {
        Stack<Integer> s = new Stack<>();

        s.push(10);
        s.push(20);

        System.out.println(s);//[10,20]
        System.out.println(s.pop());//20 
        System.out.println(s);//[10]
        System.out.println(s.peek());//10

        
    }
}