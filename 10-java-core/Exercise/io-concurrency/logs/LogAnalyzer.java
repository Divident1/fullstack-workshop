package logs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LogAnalyzer {

    public List<LogEntry> readLogs(Path file) throws IOException {
        List<LogEntry> entries = new ArrayList<>();
        List<String> lines = Files.readAllLines(file);
        for (String line : lines) {
            String[] parts = line.split(" ", 4);
            // Format: Date Time Level Message
            if (parts.length >= 4) {
                String timestamp = parts[0] + " " + parts[1];
                String level = parts[2];
                String message = parts[3];
                entries.add(new LogEntry(timestamp, level, message));
            }
        }
        return entries;
    }

    public void writeSummary(Path output, List<LogEntry> logs) throws IOException {
        Map<String, Long> counts = countByLevel(logs);
        List<String> lines = new ArrayList<>();
        lines.add("Log Summary");
        lines.add("-----------");
        counts.forEach((k, v) -> lines.add(k + ": " + v));

        lines.add("\nError Details:");
        getErrors(logs).forEach(e -> lines.add(e.timestamp() + " - " + e.message()));

        Files.write(output, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public Map<String, Long> countByLevel(List<LogEntry> logs) {
        return logs.stream()
                .collect(Collectors.groupingBy(LogEntry::level, Collectors.counting()));
    }

    public List<LogEntry> getErrors(List<LogEntry> logs) {
        return logs.stream()
                .filter(e -> "ERROR".equals(e.level()))
                .collect(Collectors.toList());
    }
}
