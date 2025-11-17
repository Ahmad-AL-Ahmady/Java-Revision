public class MyRunnable implements Runnable {

    private final String text;

    public MyRunnable(String text) {
        this.text = text;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                Thread.sleep(1000);
                System.out.println(text);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }

    // Legacy code for single threading
//    @Override
//    public void run() {
//        for (int i = 0; i <= 5; i++) {
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                System.out.println("Thread interrupted");
//            }
//
//            if (i == 5) {
//                System.out.println("Time's up!");
//                System.exit(0); // return 0;
//            }
//        }
//    }
}
