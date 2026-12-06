public class curtain {
    int price;
    String meterial;
    float length;

    public curtain(int price, String meterial, float length) {
        this.price = price;
        this.meterial = meterial;
        this.length = length;
    }

    public void displaycurtain() {
        System.out.println("Price: " + price);
        System.out.println("Meterial: " + meterial);
        System.out.println("Length: " + length);
    }
}

