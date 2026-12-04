package org.example;
public class App {

    public static void counter(int max) {
        for (int i = 0; i <= max; i++) {
            System.out.println(
                    Thread.currentThread().getName() + ": " + i
            );
            try {
                Thread.currentThread().sleep(1000);
            } catch (InterruptedException e) {
                // interrupt signal erhalten:
                // beende die Methode / den Thread kooperativ
                return;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("enter main on thread "+Thread.currentThread().getName());
        CounterRunner r1 = new CounterRunner(10);
        CounterRunner r2 = new CounterRunner(10);
        Thread thread1 = new Thread(r1);
        Thread thread2 = new Thread(r2);

        thread1.start();
        thread2.start();

        try {
            Thread.currentThread().sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        r1.stop();
        // Alternative (ohne Runnable)
        // thread1.interrupt();

        try {
            thread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        try {
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("exit main on thread "+Thread.currentThread().getName());
    }
}
