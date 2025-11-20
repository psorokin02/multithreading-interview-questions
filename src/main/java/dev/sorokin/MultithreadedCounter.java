package dev.sorokin;

public class MultithreadedCounter {

    private static class Counter {
        private int value;

        public Counter(int initValue) {
            this.value = initValue;
        }

        public void increment() {
            value++;
        }

        public int get() {
            return value;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int threadsCount = 8;
        int incrementsPerThread = 100_000;

        var counter = new Counter(0); // shared resource

        Thread[] threads = new Thread[threadsCount];
        for (int i = 0; i < threadsCount; i++) {
            Thread t = new Thread(() -> {
                for (int k = 0; k < incrementsPerThread; k++) {
                    counter.increment();
                }
            });
            threads[i] = t;
        }

        for (int i = 0; i < threadsCount; i++) {
            threads[i].start();
        }

        for (int i = 0; i < threadsCount; i++) {
            threads[i].join();
        }

        int expected = threadsCount * incrementsPerThread;
        System.out.println("expected: " + expected +", got: " + counter.get());
    }

    // 3 способа
    // 1 - synchronized
    // 2 - volatile (не поможет)
    // 3 - atomicInteger/adder
}
