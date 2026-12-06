class MyException2 extends Exception {
    MyException2(String msg) {
        super(msg);
    }
}

class eh3 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        try {
            if(b == 0) {
                throw new MyException2("This is a custom exception class");
            }
            System.out.println(a/b);
        } catch(MyException2 e) {
            System.out.println("My Exception : " + e.getMessage());
        }
    }
}
