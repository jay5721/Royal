s[0].std = sc.nextInt();
System.out.println("Enter Marks : ");
s[0].marks = sc.nextInt();

s[1] = new Student();
System.out.println("Student s[1] = " + s[1]);

System.out.println("Enter Rno : ");
s[1].rno = sc.nextInt();
sc.nextLine();
System.out.println("Enter Name : ");
s[1].name = sc.nextLine();
System.out.println("Enter Std : ");
s[1].std = sc.nextInt();
System.out.println("Enter Marks : ");
s[1].marks = sc.nextInt();

s[2] = new Student();
System.out.println("Student s[2] = " + s[2]);

System.out.println("Enter Rno : ");
s[2].rno = sc.nextInt();
sc.nextLine();
System.out.println("Enter Name : ");
s[2].name = sc.nextLine();
System.out.println("Enter Std : ");
s[2].std = sc.nextInt();
System.out.println("Enter Marks : ");
s[2].marks = sc.nextInt();

System.out.println(s[0].rno + " " + s[0].name + " " + s[0].std + " " + s[0].marks);
System.out.println(s[1].rno + " " + s[1].name + " " + s[1].std + " " + s[1].marks);
System.out.println(s[2].rno + " " + s[2].name + " " + s[2].std + " " + s[2].marks);