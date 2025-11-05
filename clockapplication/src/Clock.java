import java.text.SimpleDateFormat;
import java.util.Date;

public class Clock {

    private static String getCurrentTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss dd-MM-yyyy");
        return dateFormat.format(new Date());
    }

    public void updateAndPrintTime() {
        while (true) {
            String currentTime = getCurrentTime();
            System.out.println("Current Time: " + currentTime);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
