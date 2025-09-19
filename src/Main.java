import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // forkPool();
        //taskWithClass();

        //completableFuture();

        //asynchronTask();
    }

    private static void asynchronTask() {
        CompletableFuture<Void> completableFuture = CompletableFuture.supplyAsync(() -> {
                    System.out.println("random num");
                    return Math.random() * 100;
                }).thenApply(aDouble -> aDouble + 1000)
                .thenAccept(aDouble -> {
                    System.out.println(aDouble);
                });
    }

    private static void completableFuture() throws InterruptedException {
        CompletableFuture<String> stringCompletableFuture = new CompletableFuture<>();
        stringCompletableFuture.complete("asd");

        //System.out.println(stringCompletableFuture.get());/// works same as future get(makes main thread wait until the smth returns)

        CompletableFuture<Void> stringCompletableFuture1 = CompletableFuture.supplyAsync(() -> {/// inside must be callable
                    System.out.println(Thread.currentThread());
                    return "asd";
                }).thenApply(s -> s + " qwe") /// usable if you want to do smth on return value
                .thenAccept(s -> {/// to get the value in the end
                    System.out.println(s);
                });

        Thread.sleep(500);

       /* CompletableFuture<String> completableFuture = CompletableFuture.runAsync(() -> {
            System.out.println(Thread.currentThread());
            return "zxc";
        })*/
    }

    private static void taskWithClass() {
        int size = 5_000_000;
        double[] arr = new double[size];
        for (int i = 0; i < size; i++) {
            arr[i] = Math.random();
        }

        long start = System.currentTimeMillis();
        ForkJoinPool forkJoinPool = ForkJoinPool.commonPool();
        RecursiveTaskt recursiveTaskt = new RecursiveTaskt(arr, 0, size);
        Integer invoke = forkJoinPool.invoke(recursiveTaskt);
        long end = System.currentTimeMillis();

        System.out.println("time in ms: " + (end - start));
        System.out.println(invoke);
    }

    private static void forkPool() {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        System.out.println(availableProcessors);

        ForkJoinPool forkJoinPool = new ForkJoinPool(availableProcessors - 1);
        ForkJoinPool forkJoinPool1 = ForkJoinPool.commonPool();

        forkJoinPool1.execute(() -> System.out.println(Thread.currentThread()));

        forkJoinPool.shutdown();
        forkJoinPool1.shutdown();
    }
}
