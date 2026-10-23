public class Main {

    private static void basicThreadLoop() {
        System.out.println("Base Thread -> " + Thread.currentThread().getName());
        Runnable runnable = () -> {
          long time = (long)(Math.random() * 10000);
          System.out.println("Starting " + Thread.currentThread().getName() + " which runs for " + time / 1000.0 + "s");
          try {
              Thread.sleep(time);
          } catch (InterruptedException e) {
              e.printStackTrace();
          } finally {
              System.out.println(Thread.currentThread().getName() + " finished execution");
          }
        };

        for(int i=0; i<10; i++) {
          Thread thread = new Thread(runnable, "Thread " + i);
          thread.start();
        }
    }
    public static void main() {
        basicThreadLoop();
    }
}
