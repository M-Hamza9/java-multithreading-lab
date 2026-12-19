import java.io.IOException;
import java.util.logging.*;

public class LoggingDemo {

    private static final Logger logger =
            Logger.getLogger(LoggingDemo.class.getName());

    public static void main(String[] args) throws IOException {
        FileHandler fileHandler =
                new FileHandler("thread-log.txt", true);

        fileHandler.setFormatter(new SimpleFormatter());

        logger.addHandler(fileHandler);
        logger.setUseParentHandlers(false);

        Thread producer = new Thread(() -> {

            logger.info("Producer thread started");

            for (int i = 1; i <= 3; i++) {

                logger.info("Producer created item: " + i);
            }

            logger.info("Producer thread stopped");
        });

        Thread consumer = new Thread(() -> {

            logger.info("Consumer thread started");

            for (int i = 1; i <= 3; i++) {

                logger.info("Consumer processed item: " + i);
            }

            logger.info("Consumer thread stopped");
        });

        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logger.info("All threads completed");

        fileHandler.close();
    }
}
