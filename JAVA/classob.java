import java.util.Scanner;

public class classob {
    public static void main(String args[]) {
        // int a[] = new int[5];
        // System.out.println("int Array Object : " + a);

        Student s[] = new Student[3];            
        System.out.println("Student Array Object : " + s);

        try (Scanner sc = new Scanner(System.in)) {

            for (int i = 0; i < 3; i++) {
                s[i] = new Student();
                System.out.println("Student S[" + i + "] : " + s[i]);

                System.out.println("Enter Rno : ");
                s[i].rno = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Name : ");
                s[i].name = sc.nextLine();

                System.out.println("Enter Std : ");
                s[i].std = sc.nextInt();

                System.out.println("Enter Marks : ");
                s[i].marks = sc.nextInt();
            }

<<<<<<< HEAD
            for (int i = 0; i < 3; i++) {
                System.out.println(s[i].rno + " " + s[i].name + " " + s[i].std + " " + s[i].marks);
            }
=======
        for (int i = 0; i < 3; i++) {
            System.out.println(s[i].rno + " " + s[i].name + " " + s[i].std + " " + s[i].marks);
               }
>>>>>>> 2952401a1e395721b79e9b260823290499c2a737
        }
    }
}

class Student {
    int rno;
    String name;
    int std;
    int marks;
<<<<<<< HEAD
}
=======
}
>>>>>>> 2952401a1e395721b79e9b260823290499c2a737
