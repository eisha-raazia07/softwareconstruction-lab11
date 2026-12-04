package lab11;

public class task1 {

    static class ConcurrentThread extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Thread (1-10): " + i);
            }
        }
    }

    static class ConcurrentThreadRunnable implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                double squared = Math.pow(i, 2);
                System.out.println("Runnable (Squares): " + (int) squared);
            }
        }
    }

    public static void main(String[] args) {
        ConcurrentThread t1 = new ConcurrentThread();
        t1.start();

        Thread t2 = new Thread(new ConcurrentThreadRunnable());
        t2.start();
    }
}
