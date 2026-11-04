import java.util.ArrayList;
import java.util.concurrent.*;

public class Main {

    public static void sampleTask() {
        long time = (long)(Math.random() * 10000);
        System.out.println("Starting " + Thread.currentThread().getName() + " which runs for " + time / 1000.0 + "s");
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " completed execution");
    }

    // .execute()
    public static void excecutorServiceExecuteRunnables() {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        Runnable runnable = () -> {
            sampleTask();
            System.out.println(Thread.currentThread().getName() + " completed execution");
        };

        try {
            for(int i=0; i<20; i++) {
                executorService.execute(runnable);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            executorService.shutdown();
        }
    }

    // .submit(Runnable)
    public static void excecutorServiceSubmitRunnables() {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        ArrayList<Future> futures = new ArrayList<>();
        Runnable runnable = () -> {
            sampleTask();
        };

        try {
            for(int i=0; i<20; i++) {
                Future future = executorService.submit(runnable);
                futures.add(future);
            }

            for(Future future: futures) {
                if(future.get() != null) {
                    System.out.println(future.get());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            executorService.shutdown();
        }
    }

    // .submit(Callable)
    public static void excecutorServiceSubmitCallables() {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        ArrayList<Future> futures = new ArrayList<>();

        Callable callable = () -> {
            sampleTask();
            return Thread.currentThread().getName();
        };

        try {
            for(int i=0; i<20; i++) {
                Future future = executorService.submit(callable);
                futures.add(future);
            }

            for(Future future: futures) {
                System.out.println(future.get());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            executorService.shutdown();
        }
    }

    public static void completableFutureRunAsync() {
        for(int i=0; i<20; i++) {
            CompletableFuture.runAsync(() -> {
                sampleTask();
            });
        }
    }

    public static void completableFutureSupplyAsync() {
        for(int i=0; i<20; i++) {
            CompletableFuture.supplyAsync(() -> {
                        sampleTask();
                        return Thread.currentThread().getName();
                    })
                    .thenApply(name -> name.toUpperCase())
                    .thenAccept(name -> System.out.println(name))
                    .exceptionally(e -> {e.printStackTrace(); return null;});
            // by chaining methods this way, everything doesn't get blocked waiting for a
            // single loop to execute, like we did in excecutorServiceSubmitCallables
        }
    }

    public static void main(String[] args) {
        completableFutureSupplyAsync();
    }
}
