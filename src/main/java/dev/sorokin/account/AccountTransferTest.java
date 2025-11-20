package dev.sorokin.account;

public class AccountTransferTest {

    public static void main(String[] args) throws InterruptedException {

        var transferService = new AccountTransferService();

        var account1 = new Account(1, 100);
        var account2 = new Account(2, 100);

        for (int i = 0; i < 100000; ++i) {
//            System.out.println("Iteration " + i + " started");
            Thread thread1 = new Thread(() -> transferService.makeTransfer(account1, account2, 100), "worker-1");
            Thread thread2 = new Thread(() -> transferService.makeTransfer(account2, account1, 100), "worker-2");

            thread1.start();
            thread2.start();

            thread1.join();
            thread2.join();

//            System.out.println("Iteration " + i + " ended");
        }

        System.out.println("All iterations ended");
    }

//    private static void safeJoin(Thread... threads) {
//        if (threads == null) {
//            return;
//        }
//        for (Thread t : threads) {
//            try {
//                t.join();
//            } catch (InterruptedException e) {
//                t.interrupt();
//            }
//        }
//    }

}
