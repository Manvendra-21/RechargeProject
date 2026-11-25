import java.util.PriorityQueue;

public class AlertNotificationThread extends Thread {
    private PriorityQueue<String> alertQueue = new PriorityQueue<>();

    public AlertNotificationThread() {
        setName("SMS-Alert-Thread");
        setDaemon(true);
    }

    public synchronized void pushAlert(String message) {
        alertQueue.offer(message);
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                Thread.sleep(3000);
                synchronized (this) {
                    while (!alertQueue.isEmpty()) {
                        System.out.println("\n[SMS ALERT] >>> " + alertQueue.poll());
                    }
                }
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
