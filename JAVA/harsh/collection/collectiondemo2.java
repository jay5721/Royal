import java.util.LinkedList;

     class linkedlist1 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.add("APPLE");
        list.add("BANANA");
        list.add("MANGO");
        list.add("BLUEBERRY");
        list.add("PINEAPPLE");
        System.out.println(list);

        list.addFirst("LICHIE");
        System.out.println(list);

        list.addLast("POMOGRENATE");
        System.out.println(list);

        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        System.out.println(list.get(4));

        list.remove();
        System.out.println(list);
        list.remove(4);
        list.remove("PINEAPPLE");
        list.removeFirst();
        list.removeLast();
        System.out.println(list);

        list.set(2, "DRAGON FRUIT");
        System.out.println(list);
    }
}
