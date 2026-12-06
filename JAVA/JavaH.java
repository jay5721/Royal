import java.util.Scanner;

public class JavaH {
    public static void main(String[] args) {
        int n = 3;
        try (Scanner sc = new Scanner(System.in)) {
            int[][] arr = new int[n][n];
            int[] rs = new int[n];
            int[] cs = new int[n];
            int pds = 0, sds = 0;

    
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Enter arr[" + i + "][" + j + "] : ");
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rs[i] += arr[i][j];  
                cs[j] += arr[i][j];  

                if (i == j) {
                    pds += arr[i][j];
                }
                if (i + j == n - 1) {
                    sds += arr[i][j]; 
                }
            }
        }

        System.out.println("\nPrinting Array Elements\n-----------------------");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nRow sums\n-----------------------");
        for (int i = 0; i < n; i++) {
            System.out.println("Row " + i + " sum = " + rs[i]);
        }

       System.out.println("\nColumn sums\n-----------------------");
        for (int i = 0; i < n; i++) {
            System.out.println("Column " + i + " sum = " + cs[i]);
        }

            System.out.println("\\nPrimary Diagonal Sum : " + pds);
            System.out.println("Secondary Diagonal Sum : " + sds);
        }
    }
}
