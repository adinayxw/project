import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    static ArrayDeque<String> line = new ArrayDeque<>();
    static HashMap<String, Integer> arrivalTime = new HashMap<>();

    static int currentTime = 0;
    static long totalWait = 0;
    static int servedCount = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        printHelp();

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine();

            if (input.isEmpty()) continue;

            String[] parts = input.split(" ");
            String command = parts[0].toUpperCase();

            if (command.equals("HELP")) {
                printHelp();
            }

            else if (command.equals("ARRIVE")) {
                if (parts.length < 2) {
                    System.out.println("Usage: ARRIVE <name>");
                } else {
                    arrive(parts[1], false);
                }
            }

            else if (command.equals("VIP_ARRIVE")) {
                if (parts.length < 2) {
                    System.out.println("Usage: VIP_ARRIVE <name>");
                } else {
                    arrive(parts[1], true);
                }
            }

            else if (command.equals("SERVE")) {
                serve();
            }

            else if (command.equals("LEAVE")) {
                if (parts.length < 2) {
                    System.out.println("Usage: LEAVE <name>");
                } else {
                    leave(parts[1]);
                }
            }

            else if (command.equals("PEEK")) {
                peek();
            }

            else if (command.equals("SIZE")) {
                System.out.println("Size: " + line.size());
            }

            else if (command.equals("PRINT")) {
                System.out.println("Line: " + line);
            }

            else if (command.equals("TICK")) {
                if (parts.length < 2) {
                    System.out.println("Usage: TICK <minutes>");
                } else {
                    tick(parts[1]);
                }
            }

            else if (command.equals("STATS")) {
                stats();
            }

            else if (command.equals("EXIT")) {
                System.out.println("Goodbye!");
                break;
            }

            else {
                System.out.println("Unknown command.");
            }
        }
    }

    // ===== METHODS =====

    static void printHelp() {
        System.out.println("Commands:");
        System.out.println("HELP");
        System.out.println("ARRIVE <name>");
        System.out.println("VIP_ARRIVE <name>");
        System.out.println("SERVE");
        System.out.println("LEAVE <name>");
        System.out.println("PEEK");
        System.out.println("SIZE");
        System.out.println("PRINT");
        System.out.println("TICK <minutes>");
        System.out.println("STATS");
        System.out.println("EXIT");
    }

    static void arrive(String name, boolean vip) {

        if (arrivalTime.containsKey(name)) {
            System.out.println("Name already in system");
            return;
        }

        if (vip) {
            line.addFirst(name); // O(1)
            System.out.println("VIP " + name + " arrived.");
        } else {
            line.addLast(name); // O(1)
            System.out.println(name + " arrived.");
        }

        arrivalTime.put(name, currentTime);
    }

    static void serve() {

        if (line.isEmpty()) {
            System.out.println("No one to serve.");
            return;
        }

        String name = line.removeFirst(); // O(1)
        int arrival = arrivalTime.get(name);
        arrivalTime.remove(name);

        int wait = currentTime - arrival;
        totalWait += wait;
        servedCount++;

        System.out.println("Served: " + name + " (waited " + wait + " min)");
    }

    static void leave(String name) {

        boolean removed = line.remove(name); // O(n)

        if (!removed) {
            System.out.println("Not found");
        } else {
            arrivalTime.remove(name);
            System.out.println(name + " left the line.");
        }
    }

    static void peek() {
        if (line.isEmpty()) {
            System.out.println("Line is empty.");
        } else {
            System.out.println("Next: " + line.peek());
        }
    }

    static void tick(String value) {
        try {
            int minutes = Integer.parseInt(value);
            if (minutes < 0) {
                System.out.println("Time must be non-negative.");
                return;
            }
            currentTime += minutes;
            System.out.println("Current time: " + currentTime);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }

    static void stats() {
        if (servedCount == 0) {
            System.out.println("Served count = 0, Avg wait = 0.00");
        } else {
            double avg = (double) totalWait / servedCount;
            System.out.printf("Served count = %d, Avg wait = %.2f%n", servedCount, avg);
        }
    }
}