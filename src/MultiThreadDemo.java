class Calculation extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Square: " + (i * i));

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                return;
            }
        }
        System.out.println("Calculation complete successfully");
    }
}
class Logging extends Thread {

    public void run() {
        System.out.println("Logging completed");
    }
}

public class MultiThreadDemo {

    public static void main(String[] args)
            throws InterruptedException {

        Calculation t1 = new Calculation();
        Logging t2 = new Logging();

        t1.start();
        t1.join();

        t2.start();
        t2.join();

        System.out.println("All threads stopped");
    }
}
