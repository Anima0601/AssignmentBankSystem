package loggingSystem;

import java.util.*;

public class LogManager {

    private int logCounter = 1;

    private List<LogEntry> allLogs = new ArrayList<>();
    private Map<String, List<LogEntry>> accountLogs = new HashMap<>();
    private Map<ActionType, List<LogEntry>> actionLogs = new HashMap<>();
    private Deque<LogEntry> recentLogs = new ArrayDeque<>();

    public void addLog(String account, ActionType action,
                       double amount, Status status) {

        LogEntry log = new LogEntry(logCounter++, account, action, amount, status);
        allLogs.add(log);

        accountLogs.putIfAbsent(account, new ArrayList<>());
        accountLogs.get(account).add(log);

        actionLogs.putIfAbsent(action, new ArrayList<>());
        actionLogs.get(action).add(log);

        recentLogs.addLast(log);
    }

    public List<LogEntry> getLogsByAccount(String account) {
        return accountLogs.getOrDefault(account, new ArrayList<>());
    }

    public List<LogEntry> getRecentLogs(int n) {
        List<LogEntry> result = new ArrayList<>();
        Iterator<LogEntry> it = recentLogs.descendingIterator();

        while (it.hasNext() && n-- > 0) {
            result.add(it.next());
        }
        return result;
    }

    public List<LogEntry> getLogsByAction(ActionType action) {
        return actionLogs.getOrDefault(action, new ArrayList<>());
    }

    public List<LogEntry> getAllLogs() {
        return allLogs;
    }
}
