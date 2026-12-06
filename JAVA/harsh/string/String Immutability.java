class Main {
    public static void main(String[] args) {
        String s1 = new String("Hello World");

        System.out.println("Hashcode of s1 : " + s1.hashCode());

        s1 = "Namsate Duniya"; // immutable
        System.out.println("Hashcode of s1 : " + s1.hashCode());
    }
}
