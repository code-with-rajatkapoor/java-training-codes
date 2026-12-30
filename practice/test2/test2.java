class Test2 implements Runnable {
    public synchronized void run() {
        System.out.println(Thread.currentThread().getName() + " Entered ATM Room");
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + " Transaction " + i + " times");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
    }

    public static void main(String[] ar) {
        Test2 obj = new Test2();
        Thread t1 = new Thread(obj);
        t1.setName("Rajat");
        t1.setPriority(10);
        Thread t2 = new Thread(obj);
        t2.setName("Rajul");
        t2.setPriority(1);
        t1.start();
        t2.start();
    }
}