import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;

class SharedBuffer {

    private int data;
    private boolean available = false;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition();

    public void produce(int value) throws InterruptedException {

        lock.lock();

        try {

            while (available) {
                System.out.println("Producer waiting...");
                condition.await();
            }

            data = value;
            available = true;

            System.out.println("Produced: " + data);

            condition.signalAll();

        } finally {
            lock.unlock();
        }
    }
    public void consume() throws InterruptedException {

        lock.lock();

        try {

            while (!available) {
                System.out.println("Consumer waiting...");
                condition.await();
            }

            System.out.println("Consumed: " + data);

            available = false;

            condition.signalAll();

        } finally {
            lock.unlock();
        }
    }
}

public class ProducerConsumerLock {

    public static void main(String[] args) {

        SharedBuffer buffer = new SharedBuffer();

        Thread producer = new Thread(() -> {

            try {
                for (int i = 1; i <= 3; i++) {
                    buffer.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        });

        Thread consumer = new Thread(() -> {

            try {
                for (int i = 1; i <= 3; i++) {
                    buffer.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        });

        producer.start();
        consumer.start();
    }
}
