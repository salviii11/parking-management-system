import java.util.*;

class Vehicle {
    String vehicleNumber;
    String vehicleType;
    long entryTime;

    Vehicle(String number, String type) {
        this.vehicleNumber = number;
        this.vehicleType = type;
        this.entryTime = System.currentTimeMillis();
    }
}

public class parkingmanagementsystem {
    static final int TOTAL_SLOTS = 10;
    static ArrayList<Vehicle> parkedVehicles = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== Parking Management System ======");
            System.out.println("1. Vehicle Entry");
            System.out.println("2. Vehicle Exit");
            System.out.println("3. Show Parking Status");
            System.out.println("4. Show Available Slots");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addVehicle(sc);
                    break;
                case 2:
                    removeVehicle(sc);
                    break;
                case 3:
                    showStatus();
                    break;
                case 4:
                    showAvailableSlots();
                    break;
                case 5:
                    System.out.println("Exiting system... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 5);
        sc.close();
    }

    static void addVehicle(Scanner sc) {
        if (parkedVehicles.size() >= TOTAL_SLOTS) {
            System.out.println("❌ Parking Full!");
            return;
        }

        System.out.print("Enter vehicle number: ");
        String number = sc.next();
        System.out.print("Enter vehicle type (Car/Bike): ");
        String type = sc.next();

        parkedVehicles.add(new Vehicle(number, type));
        System.out.println("✅ Vehicle parked successfully!");
    }

    static void removeVehicle(Scanner sc) {
        if (parkedVehicles.isEmpty()) {
            System.out.println("⚠️ No vehicles parked.");
            return;
        }

        System.out.print("Enter vehicle number to remove: ");
        String number = sc.next();

        Vehicle found = null;
        for (Vehicle v : parkedVehicles) {
            if (v.vehicleNumber.equalsIgnoreCase(number)) {
                found = v;
                break;
            }
        }

        if (found != null) {
            long exitTime = System.currentTimeMillis();
            long duration = (exitTime - found.entryTime) / 1000; // in seconds
            double fee = duration * 0.5; // ₹0.5 per second (example)
            parkedVehicles.remove(found);

            System.out.println("✅ Vehicle exited successfully!");
            System.out.println("⏱️ Duration: " + duration + " seconds");
            System.out.println("💰 Parking Fee: ₹" + fee);
        } else {
            System.out.println("❌ Vehicle not found!");
        }
    }

    static void showStatus() {
        if (parkedVehicles.isEmpty()) {
            System.out.println("🅿️ No vehicles parked currently.");
            return;
        }

        System.out.println("\nCurrent Parked Vehicles:");
        for (Vehicle v : parkedVehicles) {
            System.out.println("- " + v.vehicleNumber + " (" + v.vehicleType + ")");
        }
    }

    static void showAvailableSlots() {
        System.out.println("Available Slots: " + (TOTAL_SLOTS - parkedVehicles.size()));
    }
}

