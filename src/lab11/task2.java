package lab11;

public class task2 {
	    private static int counter = 0;
	    private static final Object lock = new Object();

	    public static void main(String[] args) throws InterruptedException {
	        Runnable task = () -> {
	            for (int i = 0; i < 100; i++) {
	                synchronized (lock) {
	                    counter++;
	                }
	            }
	        };

	        Thread t1 = new Thread(task);
	        Thread t2 = new Thread(task);
	        Thread t3 = new Thread(task);

	        t1.start();
	        t2.start();
	        t3.start();

	        t1.join();
	        t2.join();
	        t3.join();

	        System.out.println("Final counter value: " + counter);
	    }
}

