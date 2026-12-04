package lab11;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class task4 {
    private static class BankAccount {
        private final AtomicInteger balance;

        public BankAccount(int initialBalance) {
            this.balance = new AtomicInteger(initialBalance);
        }

        public void deposit(int amount) {
            if (amount <= 0) {
                return;
            }
            balance.addAndGet(amount);
        }

        public boolean withdraw(int amount) {
            if (amount <= 0) {
                return false;
            }
            while (true) {
                int current = balance.get();
                if (current < amount) {
                    return false;
                }
                if (balance.compareAndSet(current, current - amount)) {
                    return true;
                }
            }
        }

        public int getBalance() {
            return balance.get();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int initialBalance = 1000;
        int numClients = 4;
        int transactionsPerClient = 100;
        int maxAmount = 50;

        BankAccount account = new BankAccount(initialBalance);
        AtomicInteger totalDeposited = new AtomicInteger(0);
        AtomicInteger totalWithdrawn = new AtomicInteger(0);

        Thread[] clients = new Thread[numClients];
        for (int i = 0; i < numClients; i++) {
            clients[i] = new Thread(() -> {
                ThreadLocalRandom random = ThreadLocalRandom.current();
                for (int j = 0; j < transactionsPerClient; j++) {
                    int amount = random.nextInt(1, maxAmount + 1);
                    boolean isDeposit = random.nextBoolean();

                    if (isDeposit) {
                        account.deposit(amount);
                        totalDeposited.addAndGet(amount);
                    } else {
                        if (account.withdraw(amount)) {
                            totalWithdrawn.addAndGet(amount);
                        }
                    }
                }
            }, "Client-" + (i + 1));
            clients[i].start();
        }

        for (Thread client : clients) {
            client.join();
        }

        int expectedBalance = initialBalance + totalDeposited.get() - totalWithdrawn.get();
        System.out.println("Initial balance:   " + initialBalance);
        System.out.println("Total deposited:   " + totalDeposited.get());
        System.out.println("Total withdrawn:   " + totalWithdrawn.get());
        System.out.println("Final balance:     " + account.getBalance());
        System.out.println("Expected balance:  " + expectedBalance);
        System.out.println("Balance accurate:  " + (account.getBalance() == expectedBalance));
    }
}