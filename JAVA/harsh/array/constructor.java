class Hospital
{
    String name;
    String address;
    double appointmentFees;

    Hospital()
    {
        name = "Divine Child care Hospital";
        address = "Helmet Circle";
        appointmentFees = 500;
    }

    Hospital(String name, String address, double af)
    {
        this.name = name;
        this.address = address;
        this.appointmentFees = af;
    }

    void displayData()
    {
        System.out.println("Name : " + name);
        System.out.println("Address : " + address);
        System.out.println("Appointment Fees : " + appointmentFees);
    }
}

public class constructor {
    public static void main(String[] args) {
        Hospital h1 = new Hospital(); // default
        h1.displayData();

        Hospital h2 = new Hospital("Sunflower Hospital", "Helmet Circle", 5000);
        h2.displayData();
    }
}
