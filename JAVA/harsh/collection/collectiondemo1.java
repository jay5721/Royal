import java.util.ArrayList;

class arrayList1 {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Chikoo");
      
        System.out.println(list);
        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));

        list.set(1, "Blueberry");
        System.out.println(list);

        list.remove(1);
        System.out.println(list);

        list.remove("Chikoo");
        System.out.println(list);
    }
}
