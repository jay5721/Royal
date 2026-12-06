package harsh.Method;
class StringEx {
    public static void main(String[] args) {
        String name1 = "Harsh";
        String name2 = "Vasu Patel";
        String name3 = "Dev";

        System.out.println("Name1 : " + name1);
        System.out.println("Name2 : " + name2);
        System.out.println("Name3 : " + name3);

        // Length
        System.out.println("Length of " + name1 + " is :" + name1.length());

        // charAt
        System.out.println("CharAt of " + name1 + " is :" + name1.charAt(2));

        // indexOf - first occurrence
        System.out.println("IndexOf of " + name1 + " is :" + name1.indexOf("s"));

        // lastIndexOf
        System.out.println("LastIndexOf of " + name1 + " is :" + name1.lastIndexOf("s"));

        // isEmpty
        System.out.println("Is " + name2 + " Empty :" + name2.isEmpty());

        // converting to uppercase
        System.out.println("To UpperCase :" + name1.toUpperCase());

        // converting to lowercase
        System.out.println("To lowerCase :" + name1.toLowerCase());

        // replace
        System.out.println("Replacing a with o :" + name2.replace('a', 'o'));

        // startsWith
        System.out.println("StartsWith :" + name1.startsWith("Ha"));

        // endsWith
        System.out.println("EndsWith :" + name1.endsWith("h"));

        // contains
        System.out.println("Contains :" + name1.contains("r"));

        // substring
        System.out.println("Substring :" + name1.substring(1, 3));
    }
}
