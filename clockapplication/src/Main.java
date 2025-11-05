public class Main {

    public static void main(String[] args) {
        Clock clock = new Clock();

        UpdateTimeThread updateTimeThread = new UpdateTimeThread(clock);
        updateTimeThread.start();

        PrintTimeThread printTimeThread = new PrintTimeThread(clock);
        printTimeThread.start();
    }
}
