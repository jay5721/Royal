class StringOperation {
    public static void main(String[] args) {
        String s1 = "Hello World";
        String s2 = "Hello World";

        System.out.println("Hashcode of s1 : " + s1.hashCode());
        System.out.println("Hashcode of s2 : " + s2.hashCode());

        // 1. Length
        System.out.println("1. Length of '" + s1 + "' is " + s1.length());

        // charAt
        System.out.println("2. CharAt 7th index of '" + s1 + "' is " + s1.charAt(7));

        // substring -- last index not included
        System.out.println("3. Substring(1,4) in '" + s1 + "' is " + s1.substring(1, 4));

        // equals
        System.out.println("4. s1.equals(s2) : " + s1.equals(s2));

        // equalsIgnoreCase
        System.out.println("5. s1.equalsIgnoreCase(s2) : " + s1.equalsIgnoreCase(s2));

        // * trim
        String s3 = " Shyam Sharma ";
        System.out.println("s3.trim : " + s3.trim());

        // * contains
        System.out.println("s3 contains 'Sharma' : " + s3.contains("Sharma"));

        // * replace
        System.out.println("s3.replace(S, Verma) : " + s3.replace("S", "Verma"));

        // * split
        String s4 = "Apple,Mango,Banana";
        String[] arr = s4.split(",");
        for (String ar : arr) {
            System.out.println(ar);
        }

        // * index of
        System.out.println("Index of(h) : " + s3.indexOf('h'));

        // * concat
        String s5 = "Hello ";
        System.out.println("s5.concat(s3) : " + s5.concat(s3));
    }
}
