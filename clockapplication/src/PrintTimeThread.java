public class PrintTimeThread extends Thread {
    private Clock clock;

    public PrintTimeThread(Clock clock) {
        this.clock = clock;
        setPriority(Thread.MAX_PRIORITY);
    }

    @Override
    public void run() {
        clock.updateAndPrintTime();
    }
}
