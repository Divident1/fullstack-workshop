package download;

import java.util.concurrent.Callable;

public class DownloadTask implements Callable<String> {
    private final String url;

    public DownloadTask(String url) {
        this.url = url;
    }

    @Override
    public String call() throws Exception {
        String fileName = url.substring(url.lastIndexOf('/') + 1);
        String threadName = Thread.currentThread().getName();

        System.out.println("[" + threadName + "] Downloading " + fileName + "... 0%");
        Thread.sleep(500); // Simulate work

        System.out.println("[" + threadName + "] Downloading " + fileName + "... 25%");
        Thread.sleep(500);

        System.out.println("[" + threadName + "] Downloading " + fileName + "... 50%");
        Thread.sleep(500);

        System.out.println("[" + threadName + "] Downloading " + fileName + "... 75%");
        Thread.sleep(500);

        System.out.println("[" + threadName + "] Downloading " + fileName + "... 100%");
        return fileName;
    }
}
