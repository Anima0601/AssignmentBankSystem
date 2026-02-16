package loggingSystem;

import java.util.*;

public class SuspiciousDetectorImpl implements SuspiciousDetector {

    @Override
    public List<LogEntry> detectSuspicious(List<LogEntry> logs) {
        List<LogEntry> suspiciousLogs = new ArrayList<>();
        Map<String, Deque<LogEntry>> accountRecentLogs = new HashMap<>();

        for (LogEntry log : logs) {
            String acc = log.getAccountNumber();

            accountRecentLogs.putIfAbsent(acc, new ArrayDeque<>());
            Deque<LogEntry> deque = accountRecentLogs.get(acc);

            deque.addLast(log);
            if (deque.size() > 5) {
                deque.removeFirst();
            }

            // Rule 1: Withdrawal > 50000
            if (log.getActionType() == ActionType.WITHDRAW &&
                log.getAmount() > 50000) {
                suspiciousLogs.add(log);
            }

            // Rule 2: More than 3 FAILED_LOGIN in last 5 logs
            int failedCount = 0;
            for (LogEntry l : deque) {
                if (l.getActionType() == ActionType.FAILED_LOGIN) {
                    failedCount++;
                }
            }

            if (failedCount > 3) {
                suspiciousLogs.add(log);
            }
        }
        return suspiciousLogs;
    }
}
