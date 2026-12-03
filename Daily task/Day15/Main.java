import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        try {
            Callable<Integer> calculateTotal = () -> 250 + 400 + 600;
            Future<Integer> future = executor.submit(calculateTotal);

            System.out.println("Task submitted.");
            System.out.println("Total listing value: Rs. " + future.get());

            CompletableFuture<String> message =
                    CompletableFuture.supplyAsync(
                            () -> "Background task completed");

            System.out.println(message.thenApply(String::toUpperCase).get());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Task was interrupted.");
        } catch (ExecutionException e) {
            System.out.println("Task failed: " + e.getMessage());
        } finally {
            executor.shutdown();
        }
    }
}
