// Day 100 · CompletableFuture: Asynchronous Pipelines
// supplyAsync, thenApply, thenCombine and join
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.concurrent.CompletableFuture;

public class Example1 {
    static double fetchSolarForecast() { sleep(120); return 42.5; }      // kWh, pretend remote call
    static double fetchLoadForecast() { sleep(100); return 58.0; }
    static double fetchTariff() { sleep(80); return 7.4; }

    static void sleep(long ms) { try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }

    public static void main(String[] args) {
        long t0 = System.nanoTime();
        CompletableFuture<Double> solar = CompletableFuture.supplyAsync(Example1::fetchSolarForecast);
        CompletableFuture<Double> load = CompletableFuture.supplyAsync(Example1::fetchLoadForecast);
        CompletableFuture<Double> tariff = CompletableFuture.supplyAsync(Example1::fetchTariff);

        CompletableFuture<String> plan = solar.thenCombine(load, (s, l) -> l - s)       // grid import needed
            .thenCombine(tariff, (importKwh, rate) -> String.format("import %.1f kWh, cost Rs %.2f", importKwh, importKwh * rate))
            .thenApply(s -> "Tomorrow: " + s);

        System.out.println(plan.join());
        long parallelMs = (System.nanoTime() - t0) / 1_000_000;

        long t1 = System.nanoTime();
        double seq = fetchLoadForecast() - fetchSolarForecast() + fetchTariff() * 0;   // the same calls one after another
        long sequentialMs = (System.nanoTime() - t1) / 1_000_000;
        System.out.println("async version faster than calling one after another: " + (parallelMs < sequentialMs) + " (" + seq + " kWh either way)");
    }
}
