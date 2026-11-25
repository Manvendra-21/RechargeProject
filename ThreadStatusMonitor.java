public class ThreadStatusMonitor {
    public static void printThreadStates(Thread t1, Thread t2, Thread t3) {
        System.out.println("\n--- BACKGROUND THREAD LIFECYCLE STATES ---");
        System.out.println(t1.getName() + " : " + t1.getState() + " (Daemon: " + t1.isDaemon() + ")");
        System.out.println(t2.getName() + " : " + t2.getState() + " (Daemon: " + t2.isDaemon() + ")");
        System.out.println(t3.getName() + " : " + t3.getState() + " (Daemon: " + t3.isDaemon() + ")");
        System.out.println("------------------------------------------");
    }
}
