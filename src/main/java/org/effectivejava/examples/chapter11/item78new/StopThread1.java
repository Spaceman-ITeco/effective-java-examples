package org.effectivejava.examples.chapter11.item78new;

import java.util.concurrent.TimeUnit;

// Cooperative thread termination with a volatile field
public class StopThread1 {
    private static volatile boolean stopRequested;
    public static void main(String[] args)
            throws InterruptedException {
        Thread backgroundThread = new Thread(() -> {
            int i = 0;
            while (!stopRequested)
                i++;
        });
        backgroundThread.start();
        TimeUnit.SECONDS.sleep(1);
        stopRequested = true;
    }
}
