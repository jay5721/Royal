class User1 extends Thread {
    public void run() {
        try {
            System.out.println("User 1 Entered Card");
            Thread.sleep(1000);
            System.out.println("User 1 entered pin");
            Thread.sleep(1000);
            System.out.println("User 1 has withdrawn cash");
            Thread.sleep(1000);
            System.out.println("User 1 : Transaction Completed");
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

class User2 extends Thread {
    public void run() {
        try {
            System.out.println("User 2 Entered Card");
            Thread.sleep(1000);
            System.out.println("User 2 entered pin");
            Thread.sleep(1000);
            System.out.println("User 2 has withdrawn cash");
            Thread.sleep(1000);
            System.out.println("User 2 : Transaction Completed");
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

class User3 extends Thread {
    public void run() {
        try {
            System.out.println("User 3 Entered Card");
            Thread.sleep(1000);
            System.out.println("User 3 entered pin");
            Thread.sleep(1000);
            System.out.println("User 3 has withdrawn cash");
            Thread.sleep(1000);
            System.out.println("User 3 : Transaction Completed");
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

class Thread3 {
    public static void main(String[] args) {
        User1 t1 = new User1();
        User2 t2 = new User2();
        User3 t3 = new User3();

        t1.start();
        t2.start();
        t3.start();
    }
}
