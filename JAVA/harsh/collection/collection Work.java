import java.util.LinkedList;
import java.util.Queue;

class Queue1 {
    public static void main(String[] args) {
        
        Queue<String> qu = new LinkedList<>();   
        qu.add("Apple");
        qu.add("Banana");
        qu.add("Cherry");
        qu.add("Mango");

        System.out.println("Queue after adding: " + qu);

        
        System.out.println("Peek: " + qu.peek());

        
        System.out.println("Removed: " + qu.remove());
        System.out.println("Queue after removing: " + qu);

        
        System.out.println("Size: " + qu.size());

        
        System.out.println("Contains Banana? " + qu.contains("Banana"));

        
        System.out.println("Is queue empty? " + qu.isEmpty());
    }
}
