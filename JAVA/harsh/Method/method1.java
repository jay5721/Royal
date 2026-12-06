import java.util.Scanner;

public class method1 {

    // * returnType function_Name(){ // logic }

    static void greet() {
        System.out.println("Hello User , Welcome to the Application");
    }

    static void add() {
        int a, b;
        int sum;

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter two numbers : ");
            a = sc.nextInt();
            b = sc.nextInt();

            sum = a + b;

            System.out.println("Addition of a and b is " + sum);
        }
    }

    public static void main(String[] args) {
        // executable part
        greet(); // * function calling
        add();
    }
}
