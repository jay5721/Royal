interface Animal {
    public static final int AGE = 45;
    public static final String NAME = "Sheru";

    void show();
}

class Dog implements Animal {
    @Override
    public void show() {
        System.out.println(Animal.NAME);
        System.out.println("Dog barks");
    }
}

public class inter {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.show();
    }
}
