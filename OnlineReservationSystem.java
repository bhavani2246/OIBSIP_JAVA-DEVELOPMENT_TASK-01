import java.util.*;

// Main Class
public class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);

    // Dummy login credentials
    static String USERNAME = "admin";
    static String PASSWORD = "1234";

    // Active reservations
    static Map<String, Reservation> database = new HashMap<>();

    // Cancelled reservations
    static Map<String, Reservation> cancelledDatabase = new HashMap<>();

    // Train Database
    static Map<Integer, String> trains = new HashMap<>();

    static {
        trains.put(101, "Express A");
        trains.put(102, "Superfast B");
        trains.put(103, "Passenger C");
    }

    public static void main(String[] args) {

        // Login attempts
        int attempts = 3;
        boolean loggedIn = false;

        while (attempts > 0) {
            if (login()) {
                loggedIn = true;
                break;
            } else {
                attempts--;
                System.out.println("Invalid login! Attempts left: " + attempts);
            }
        }

        if (!loggedIn) {
            System.out.println("Too many failed attempts. Exiting...");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== ONLINE RESERVATION SYSTEM =====");
            System.out.println("1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. View Reservation Details");
            System.out.println("4. View Cancellation History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    makeReservation();
                    break;
                case 2:
                    cancelReservation();
                    break;
                case 3:
                    viewReservation();
                    break;
                case 4:
                    viewCancelled();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // LOGIN MODULE
    public static boolean login() {
        System.out.println("\n===== LOGIN =====");
        System.out.print("Enter Username: ");
        String user = sc.next();
        System.out.print("Enter Password: ");
        String pass = sc.next();

        return user.equalsIgnoreCase(USERNAME) && pass.equals(PASSWORD);
    }

    // RESERVATION MODULE
    public static void makeReservation() {
        sc.nextLine();

        System.out.println("\n===== RESERVATION FORM =====");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        int trainNo;
        String trainName;

        // Validate Train Number
        while (true) {
            System.out.print("Enter Train Number: ");
            trainNo = sc.nextInt();
            sc.nextLine();

            trainName = getTrainName(trainNo);

            if (!trainName.equals("Unknown Train")) {
                break;
            } else {
                System.out.println("Invalid train number! Try again.");
            }
        }

        System.out.println("Train Name: " + trainName);

        // Updated Class Types (Sleeper / AC / General)
        String classType;
        while (true) {
            System.out.print("Enter Class Type (Sleeper/AC/General): ");
            classType = sc.nextLine();

            if (classType.equalsIgnoreCase("Sleeper") ||
                classType.equalsIgnoreCase("AC") ||
                classType.equalsIgnoreCase("General")) {
                break;
            } else {
                System.out.println("Invalid class! Enter Sleeper, AC, or General.");
            }
        }

        System.out.print("Enter Date of Journey: ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        String pnr = generatePNR();

        Reservation res = new Reservation(pnr, name, trainNo, trainName, classType, date, from, to);
        database.put(pnr, res);

        System.out.println("\n===== RESERVATION SUCCESSFUL =====");
        System.out.println("Your PNR Number: " + pnr);
    }

    // CANCELLATION MODULE
    public static void cancelReservation() {
        System.out.print("\nEnter PNR Number: ");
        String pnr = sc.next();

        if (database.containsKey(pnr)) {
            Reservation res = database.get(pnr);

            System.out.println("\n===== RESERVATION DETAILS =====");
            res.display();

            System.out.print("Confirm cancellation? (yes/no): ");
            String confirm = sc.next();

            if (confirm.equalsIgnoreCase("yes")) {
                database.remove(pnr);
                cancelledDatabase.put(pnr, res);
                System.out.println("Reservation Cancelled Successfully!");
            } else {
                System.out.println("Cancellation Aborted.");
            }

        } else {
            System.out.println("PNR not found!");
        }
    }

    // VIEW RESERVATION
    public static void viewReservation() {
        System.out.print("\nEnter PNR Number: ");
        String pnr = sc.next();

        if (database.containsKey(pnr)) {
            System.out.println("\n===== RESERVATION DETAILS =====");
            database.get(pnr).display();
        } else {
            System.out.println("No active reservation found!");
        }
    }

    // VIEW CANCELLED
    public static void viewCancelled() {
        System.out.print("\nEnter PNR Number: ");
        String pnr = sc.next();

        if (cancelledDatabase.containsKey(pnr)) {
            System.out.println("\n===== CANCELLED RESERVATION DETAILS =====");
            cancelledDatabase.get(pnr).display();
        } else {
            System.out.println("No cancelled record found!");
        }
    }

    // Generate Unique & Formatted PNR
    public static String generatePNR() {
        String pnr;
        do {
            int num = (int)(java.lang.Math.random() * 100000);
            pnr = String.format("PNR%05d", num);
        } while (database.containsKey(pnr) || cancelledDatabase.containsKey(pnr));
        return pnr;
    }

    // Get Train Name
    public static String getTrainName(int trainNo) {
        return trains.getOrDefault(trainNo, "Unknown Train");
    }
}

// Reservation Class
class Reservation {
    String pnr, name, trainName, classType, date, from, to;
    int trainNo;

    public Reservation(String pnr, String name, int trainNo, String trainName,
                       String classType, String date, String from, String to) {
        this.pnr = pnr;
        this.name = name;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.classType = classType;
        this.date = date;
        this.from = from;
        this.to = to;
    }

    public void display() {
        System.out.println("PNR: " + pnr);
        System.out.println("Name: " + name);
        System.out.println("Train No: " + trainNo);
        System.out.println("Train Name: " + trainName);
        System.out.println("Class: " + classType);
        System.out.println("Date: " + date);
        System.out.println("From: " + from);
        System.out.println("To: " + to);
    }
}