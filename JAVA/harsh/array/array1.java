
import java.util.Scanner;

public class array1 {

    public static void main(String[] args) {
        int n = 5;
        int[] arr = new int[5]; // size of array
        Scanner sc = new Scanner(System.in); // input
        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "] : ");
            arr[i] = sc.nextInt();
        }

        // display
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + "\t");
        }

        System.out.println();
        for (int x : arr) {
            System.out.print(x + "\t");
        }

        System.out.println();

        // searching element
        boolean isElementFound = false;
        System.out.print("Enter the element you want to search : ");
        int target = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                System.out.println("Element found at " + i + " index");
                isElementFound = true;
                break;
            }
        }

        if (!isElementFound) {
            System.out.println("Element not present in the array");
        }

        // 2D array input
        int[][] arr2 = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Enter arr2[" + i + "][" + j + "] : ");
                arr2[i][j] = sc.nextInt();
            }
        }

        System.out.println();

        // 2D array display
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr2[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}
