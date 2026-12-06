empolyee.java
class Employee {
    int id;
    String name;
    double salary;
    String dsgn; // designation
    static String orgName;
    double fixedSalary;
    int presentDays;
    double totalSalary;

    // Method to scan data
    void scanData(int id, String name, double fixedSalary, String dsgn, int presentDays) {
        this.id = id;
        this.name = name;
        this.fixedSalary = fixedSalary;
        this.dsgn = dsgn;
        this.presentDays = presentDays;
    }

    // Method to calculate salary
    void calculateSalary() {
        totalSalary = (fixedSalary / 30) * presentDays;
    }

    // Method to display data
    void dispData() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Designation: " + dsgn);
        System.out.println("Fixed Salary: " + fixedSalary);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Total Salary: " + totalSalary);
        System.out.println("Organization: " + orgName);
    }
}
