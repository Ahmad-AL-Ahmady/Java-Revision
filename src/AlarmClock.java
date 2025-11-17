import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class AlarmClock implements Runnable{

    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner scanner;

    public AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner) {
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }

    @Override
    public void run() {
        while (LocalTime.now().isBefore(alarmTime)) {
            try {
                Thread.sleep(1000);
                System.out.printf("\rThe time now is: " + LocalTime.now().truncatedTo(ChronoUnit.SECONDS));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("\nAlarm is Going.\nWAKE UP! WAKE UP!");
        Toolkit.getDefaultToolkit().beep(); // use any sound
//        playSound(this.filePath);
    }

    private void playSound(String filePath) {
        File file = new File(filePath);

        try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file)){
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();

//            Thread.sleep(5000);
            System.out.print("Press enter to stop the alarm: ");
            scanner.nextLine();
            clip.stop();

            scanner.close();

        } catch (UnsupportedAudioFileException e) {
            System.out.println("Error: " + e.getMessage() + "Unsupported Format.");
        } catch (LineUnavailableException e) {
            System.out.println("Error: " + e.getMessage() + "Audio is unavailable.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage() + "Something went wrong.");
        }
    }
}
