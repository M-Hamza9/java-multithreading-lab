class Calculation extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Square: " + (i * i));

            try {
                // Pause thread for 1 second
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                return;
            }
        }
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

        // Start calculation thread
        t1.start();

        // Wait for calculation to finish
        t1.join();

        // Start logging thread
        t2.start();

        // Wait for logging to finish
        t2.join();

        System.out.println("All threads stopped");
    }
}
