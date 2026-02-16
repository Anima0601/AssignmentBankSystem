package loggingSystem;

import java.util.List;

public interface SuspiciousDetector {
    List<LogEntry> detectSuspicious(List<LogEntry> logs);
}
