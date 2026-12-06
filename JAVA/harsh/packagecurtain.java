public class packagecurtain {
    int price;
    String material;
    float length;

    public packagecurtain(int price, String material, float length) {
        this.price = price;
        this.material = material;
        this.length = length;
    }

    public void displayCurtain() {
        System.out.println("Price: " + price);
        System.out.println("Material: " + material);
        System.out.println("Length: " + length + " meters");
    }

    public static void main(String[] args) {
        packagecurtain c1 = new packagecurtain(1200, "Cotton", 2.5f);
        packagecurtain c2 = new packagecurtain(2500, "Silk", 3.0f);

        System.out.println("Curtain 1 Details:");
        c1.displayCurtain();

        System.out.println("\nCurtain 2 Details:");
        c2.displayCurtain();
    }
}
