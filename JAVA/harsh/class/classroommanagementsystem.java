abstract class CmsPerson {
    private String name;
    private int id;
    private int age;
    private String mobileNumber;

    CmsPerson(String n, int i, int a, String mn) {
        name = n;
        id = i;
        age = a;
        mobileNumber = mn;
    }

    String getName() {
        return name;
    }

    int getId() {
        return id;
    }

    int getAge() {
        return age;
    }

    String getMobileNumber() {
        return mobileNumber;
    }

    abstract void showRole();

    void displayBasicInfo() {
        System.out.println("Name : " + getName());
        System.out.println("Age : " + getAge());
        System.out.println("Id : " + getId());
        System.out.println("Mobile Number : " + getMobileNumber());
    }
}

class Student extends CmsPerson {
    private String course;
    private double marks;
    private String grade;
    private int attendance;
    private static int totalStudents = 0;

    Student(String c, double ma, String gr, int at, String n, int i, int a, String mn) {
        super(n, i, a, mn);
        course = c;
        marks = ma;
        grade = gr;
        attendance = at;
        totalStudents++;
    }

    Student(String name, int id) {
        super(name, id, 18, "Not Available");
        course = "Not Assigned";
        marks = 0;
        grade = "Not Calculated";
        attendance = 0;
        totalStudents++;
    }

    void calculateGrade() {
        if (marks >= 90)
            grade = "A";
        else if (marks >= 75)
            grade = "B";
        else if (marks >= 60)
            grade = "C";
        else if (marks >= 40)
            grade = "D";
        else
            grade = "Fail";
    }

    void updateAttendance(int days) {
        attendance += days;
    }

    void updateAttendance() {
        attendance++;
    }

    void displayStudent() {
        displayBasicInfo();
        System.out.println("Course : " + course);
        System.out.println("Marks : " + marks);
        System.out.println("Grade : " + grade);
        System.out.println("Attendance : " + attendance + "\n");
    }

        @Override
        void showRole() {
        System.out.println("Role : Student");
    }
}

class CmsTeacher extends CmsPerson {
    private String subject;
    private double salary;
    private int experience;
    static int totalTeacher = 0;

    CmsTeacher(String sub, double sal, int exp, String n, int i, int age, String mob) {
        super(n, i, age, mob);
        subject = sub;
        salary = sal;
        experience = exp;
        totalTeacher++;
    }

    CmsTeacher(String name, int id) {
        super(name, id, 18, "Not Avaialble");
        subject = "Unknown";
        salary = 30000;
        experience = 0;
        totalTeacher++;
    }

    void increaseSalary(double amount) {
        salary += amount;
    }

    void increaseSalary(double amount, double bonus) {
        salary += amount + bonus;
    }

    void displayTeacher() {
        displayBasicInfo();
        System.out.println("Subject : " + subject);
        System.out.println("Salary : " + salary);
        System.out.println("Experience : " + experience + "\n");

    }

    @Override
    void showRole() {
        System.out.println("Role : Teacher");
    }

}

class Classroom {
    String classRoomName;
    Student[] student;
    CmsTeacher[] teacher;
    int studentCount = 0;
    int teacherCount = 0;
    int teacherArraySize;
    int studentArraySize;
    static int classroomCounter;

    Classroom(String cn, int sc, int tc) {
        classRoomName = cn;
        student = new Student[sc];
        ;
        teacher = new CmsTeacher[tc];

        studentArraySize = sc;
        teacherArraySize = tc;
        // studentCount = sc;
        // teacherCount = tc;
        classroomCounter++;
    }

    void addStudent(Student s) {
        if (studentCount < studentArraySize) {
            student[studentCount++] = s;
        } else {
            System.out.println("No More Student Space Available");
        }
    }

    void addTeacher(CmsTeacher t) {
        if (teacherCount < teacherArraySize) {
            teacher[teacherCount++] = t;
        } else {
            System.out.println("No More Teacher Space Available");
        }
    }

    void showAllStudents() {
        if (studentCount == 0) {
            System.out.println("NO STUDENT AVAILABLE TO DISPLAY");
        } else {
            for (int i = 0; i < studentCount; i++) {
                student[i].displayStudent();
            }
        }
    }

    void showAllTeachers() {
        if (teacherCount == 0) {
            System.out.println("NO TEACHER AVAILABLE TO DISPLAY");
        } else {
            for (int i = 0; i < teacherCount; i++) {
                teacher[i].displayTeacher();
            }
        }
    }

    static int getTotalClassRoomCount() {
        return classroomCounter;
    }
}

class ClassRoomManagement {
    public static void main(String[] args) {
        CmsPerson p1 = new Student("Jacob", 101);
        CmsPerson p2 = new CmsTeacher("Palki Sharma", 201);

        p1.showRole();
        p2.showRole();

        Classroom c1 = new Classroom("Jackson5", 5, 10);
        Classroom c2 = new Classroom("Jackson5", 5, 10);
        Classroom c3 = new Classroom("Jackson5", 5, 10);

        Student s = new Student("Ram", 11);

        c1.addStudent(s);

        c1.showAllStudents();

        System.out.println("Total Classrooms Are : " + Classroom.getTotalClassRoomCount());
    }
}