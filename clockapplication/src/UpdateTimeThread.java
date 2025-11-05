public class UpdateTimeThread extends Thread {
    private Clock clock;

    public UpdateTimeThread(Clock clock) {
        this.clock = clock;
        setPriority(Thread.MIN_PRIORITY);
    }

    @Override
    public void run() {
        clock.updateAndPrintTime();
    }
}
