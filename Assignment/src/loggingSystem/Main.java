package loggingSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LogManager manager = new LogManager();
        SuspiciousDetector detector = new SuspiciousDetectorImpl();

        while (true) {
            System.out.println("\n1.Add Log");
            System.out.println("2.Get Logs by Account");
            System.out.println("3.Get Recent Logs");
            System.out.println("4.Detect Suspicious Activity");
            System.out.println("5.Search by Action");
            System.out.println("6.Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Account Number: ");
                    String acc = sc.next();

                    System.out.print("Action Type: ");
                    ActionType action =
                            ActionType.valueOf(sc.next().toUpperCase());

                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    System.out.print("Status: ");
                    Status status =
                            Status.valueOf(sc.next().toUpperCase());

                    manager.addLog(acc, action, amt, status);
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    manager.getLogsByAccount(sc.next())
                           .forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter N: ");
                    manager.getRecentLogs(sc.nextInt())
                           .forEach(System.out::println);
                    break;

                case 4:
                    detector.detectSuspicious(manager.getAllLogs())
                            .forEach(System.out::println);
                    break;

                case 5:
                    System.out.print("Action Type: ");
                    manager.getLogsByAction(
                            ActionType.valueOf(sc.next().toUpperCase()))
                           .forEach(System.out::println);
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
