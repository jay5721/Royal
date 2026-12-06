import java.util.Scanner;
 public class testapp4 
 {
     public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
     System.err.println("enter character: ");

     String valuestr = sc.next();
     System.out.println("character value: " + valuestr);
    System.out.println("enter name: ");
    String name = sc.next();
    System.out.println("name: " + name);
    }
}
}
        
