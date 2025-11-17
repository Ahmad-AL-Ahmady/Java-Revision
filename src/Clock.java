import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Clock extends Thread {

    Clock() {
        this.start();
    }


    @Override
    public void run() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        while (true) {
            LocalDateTime now = LocalDateTime.now();
            String timeNow = now.format(formatter);
            System.out.printf("\r"+timeNow);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
