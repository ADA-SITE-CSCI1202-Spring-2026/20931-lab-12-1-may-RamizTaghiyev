public class ThreadBug {
    public static void main(String[] args) {

        Thread t = new Thread(() -> {
            System.out.println("Running in another thread");
        });

        //before it was run()
        t.start();

        System.out.println("Main finished");
    }
}


    // difference between starts and run
   //run calles the method on the current thred (no new thread)
  // starts create a new thred 