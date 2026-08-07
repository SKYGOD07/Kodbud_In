import java.text.SimpleDateFormat;
import java.util.Date;

public class DigitalClock {
    public static void main(String[] args) {
        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");
        System.out.println("Digital Clock Started (Press Ctrl+C to stop)");
        
        while (true) {
            Date date = new Date();
            // \r allows overwriting the current line on the console
            System.out.print("\rCurrent Time: " + formatter.format(date));
            
            try {
                // Wait for 1 second (1000 milliseconds)
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("\nClock interrupted.");
                break;
            }
        }
    }
}
