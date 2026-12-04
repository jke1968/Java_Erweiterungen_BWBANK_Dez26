package org.example;

public class CounterRunner implements Runnable{
    private boolean stopFlag;
    private  int max;
    public CounterRunner(int max) {
        stopFlag = false;
        this.max = max;
    }

    private void counter() {
        for (int i = 0; i <= max; i++) {
            System.out.println(
                    Thread.currentThread().getName() + ": " + i
            );
            if(stopFlag) {
                return;
            }
            try {
                Thread.currentThread().sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void run() {
        counter();
    }

    public void stop() {
        stopFlag = true;
    }

}
