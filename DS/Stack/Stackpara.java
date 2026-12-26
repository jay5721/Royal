import java.util.Stack;
import java.util.Scanner;

public class Stackpara {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.println("Enter numbers to push onto the stack (type 'exit' to stop):");
        while (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            stack.push(number);
            System.out.println("Pushed: " + number);
        }

        System.out.println("Stack contents:");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }

        scanner.close();
    }
}   