public class DaemonThread {

    public static void main(String[] args) throws InterruptedException {

        Thread daemon = new Thread(() -> {
            while (true) {
                System.out.println("Daemon thread is running...");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        daemon.setDaemon(true);
        daemon.start();


        System.out.println("Main thread finished");
    }
}
