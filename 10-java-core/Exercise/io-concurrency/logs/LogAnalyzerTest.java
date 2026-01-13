package logs;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class LogAnalyzerTest {
    public static void main(String[] args) {
        try {
            LogAnalyzer analyzer = new LogAnalyzer();
            Path logFile = Paths.get("logs/app.log");

            // Read
            List<LogEntry> logs = analyzer.readLogs(logFile);
            System.out.println("Total logs read: " + logs.size());

            // Count
            Map<String, Long> counts = analyzer.countByLevel(logs);
            System.out.println("Counts: " + counts);

            // Errors
            List<LogEntry> errors = analyzer.getErrors(logs);
            System.out.println("Error count: " + errors.size());

            // Write Summary
            Path summaryFile = Paths.get("logs/summary.txt");
            analyzer.writeSummary(summaryFile, logs);
            System.out.println("Summary written to " + summaryFile.toAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
