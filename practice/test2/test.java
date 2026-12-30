class Test extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread name = " + Thread.currentThread().getName() 
                               + " i = " + i 
                               + " Priority = " + Thread.currentThread().getPriority());
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] ar) {
        Test t1 = new Test();
        t1.setPriority(10); // MAX_PRIORITY
        t1.setName("one");

        Test t2 = new Test();
        t2.setPriority(1);  // MIN_PRIORITY
        t2.setName("two");

        t1.start();
        t2.start();
    }
}