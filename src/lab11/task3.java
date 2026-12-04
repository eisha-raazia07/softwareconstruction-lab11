package lab11;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class task3 {
    public static void main(String[] args) throws InterruptedException {
        List<String> sharedList = new CopyOnWriteArrayList<>();

        Runnable writerTask = () -> {
            String threadName = Thread.currentThread().getName();
            for (int i = 1; i <= 50; i++) {
                sharedList.add(threadName + "-item-" + i);
            }
        };

        Runnable readerTask = () -> {
            for (int i = 0; i < 50; i++) {
                int snapshotSize = sharedList.size();
                for (String entry : sharedList) {
                    if (entry == null) {
                        throw new IllegalStateException("Unexpected null entry");
                    }
                }
                if (snapshotSize < 0) {
                    throw new IllegalStateException("Invalid size");
                }
            }
        };

        Thread writer1 = new Thread(writerTask, "Writer-1");
        Thread writer2 = new Thread(writerTask, "Writer-2");
        Thread reader1 = new Thread(readerTask, "Reader-1");
        Thread reader2 = new Thread(readerTask, "Reader-2");

        writer1.start();
        writer2.start();
        reader1.start();
        reader2.start();

        writer1.join();
        writer2.join();
        reader1.join();
        reader2.join();

        System.out.println("Final list size: " + sharedList.size());
    }
}
