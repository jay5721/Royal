class Device {
    private double price;
    private String make;
    private String model;


    Device(double price, String ma, String mo) {
        this.price = price;
        make = ma;
        model = mo;
    }

    public Device(String make, String model, double price) {
        this.make = make;
        this.model = model;
        this.price = price;
    }


    void displayDevice() {
        System.out.println("Price : " + price);
        System.out.println("Make : " + make);
        System.out.println("Model : " + model);
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}


class TV extends Device {
    int size;
    boolean SmartTV;
    String displayType;


    TV(double price, String ma, String mo, int size, boolean SmartTV, String displayType) {
        super(price, ma, mo); 
        this.size = size;
        this.SmartTV = SmartTV;
        this.displayType = displayType;
    }


    void displayTV() {
        displayDevice();
        System.out.println("Size : " + size);
        System.out.println("Is it a smart TV : " + (SmartTV ? "YES" : "NO"));
        System.out.println("Display Type : " + displayType);
    }
}


public class singleinheritence {
    public static void main(String[] args) {
        TV Onida = new TV(52600, "Onida", "Ultra Turbo", 55, true, "Liquid Crystal Display");
        Onida.displayTV();
    }
}
