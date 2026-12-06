import java.util.*;
import static java.lang.System.*;

public class jay {
    public static void main(String args[]) {
        Scanner sc = new Scanner(in);

        double no1, no2, ans;
        int choice;

        out.println("Enter No1 : ");
        no1 = sc.nextDouble();
        out.println("Enter No2 : ");
        no2 = sc.nextDouble();

        out.println("\n--- Calculator Menu ---");
        out.println("1. Addition");
        out.println("2. Subtraction");
        out.println("3. Multiplication");
        out.println("4. Division");
        out.print("Enter your choice (1-4): ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                ans = no1 + no2;
                out.println("Addition : " + ans);
                break;
            case 2:
                ans = no1 - no2;
                out.println("Subtraction : " + ans);
                break;
            case 3:
                ans = no1 * no2;
                out.println("Multiplication : " + ans);
                break;
            case 4:
                if (no2 != 0) {
                    ans = no1 / no2;
                    out.println("Division : " + ans);
                } else {
                    out.println("Cannot divide by zero.");
                }
                break;
            default:
                out.println("Invalid choice.");
        }

        sc.close();
    }
}