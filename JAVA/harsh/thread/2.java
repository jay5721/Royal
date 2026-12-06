class EvenThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i <= 10; i += 2) {
            System.out.println("EVEN : " + i + "\tname : " + getName());
        }
    }
}

class OddThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 11; i += 2) {
            System.out.println("Odd : " + i + "\tname : " + getName());
        }
    }
}

class Thread2 {
    public static void main(String[] args) {
        EvenThread t1 = new EvenThread();
        OddThread t2 = new OddThread();

        t1.start();
        t2.start();
    }
}
