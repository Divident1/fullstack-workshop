package download;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class DownloadManager {
    private final ExecutorService executor;
    private final AtomicInteger totalDownloaded = new AtomicInteger(0);

    public DownloadManager(int threadPoolSize) {
        this.executor = Executors.newFixedThreadPool(threadPoolSize);
    }

    public Future<String> download(String url) {
        return executor.submit(() -> {
            try {
                String result = new DownloadTask(url).call();
                totalDownloaded.incrementAndGet();
                return result;
            } catch (Exception e) {
                // If interrupted or failed, rethrow as unchecked or handle
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                throw new RuntimeException(e);
            }
        });
    }

    public void downloadAll(List<String> urls) {
        List<Future<String>> futures = new ArrayList<>();
        for (String url : urls) {
            futures.add(download(url));
        }

        for (Future<String> future : futures) {
            try {
                // Determine remaining time or just wait? Req says "Timeout (30 seconds max per
                // download)"
                // But typically for "downloadAll" we might wait 30s total or per task?
                // Let's assume 30s per task wait for simplicity in loop, or 30s global?
                // "Timeout (30 seconds max per download)" usually implies future.get(30,
                // TimeUnit.SECONDS)
                future.get(30, TimeUnit.SECONDS);
            } catch (Exception e) {
                System.err.println("Download failed: " + e.getMessage());
            }
        }
    }

    public int getTotalDownloaded() {
        return totalDownloaded.get();
    }

    public void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
    }
}
