package dev.sorokin;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Необходимо провести ревью - все ли в коде хорошо?
class Scratch {
    private static final Logger log = LoggerFactory.getLogger(Scratch.class);

    private static volatile boolean ready = false;
    private static final Lock rLock = new ReentrantLock();
    private static final Condition readyCondition = rLock.newCondition();

    private static void waitAndLog() {

        try {
            rLock.lock();
            log.info("rLock acquired, ready: {}", ready);
            if (!ready)
                readyCondition.await();
            log.info("ready was awaited: {}", ready);
        } catch (InterruptedException e) {
            throw new RuntimeException(e); // 1
        } finally {
            rLock.unlock();
        }
    }

    public static void main(String[] args) {
        new Thread(Scratch::waitAndLog).start();

        try {
            rLock.lock();
            ready = true;
            log.info("signal about ready");
            readyCondition.signal();
        } finally {
            rLock.unlock();
        }
    }
}