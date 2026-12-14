import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final ParcelScheduler SCHEDULER = new ParcelScheduler();

    public static void main(String[] args) {
        System.out.println("===============================================");
        System.out.println("       PARCEL MANAGEMENT SYSTEM");
        System.out.println("===============================================");
        chooseStartingData();
        System.out.println("\nReady! Current parcel records: " + SCHEDULER.size());
        System.out.println("You can add your own parcels at any time using option 1.");
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ", 0, 10);
            switch (choice) {
                case 1: addParcel(); break;
                case 2: displayParcels(SCHEDULER.allParcels(), "ALL PARCELS"); break;
                case 3: displayParcels(SCHEDULER.sortedByDeadline(), "SORTED BY DELIVERY DEADLINE"); break;
                case 4: displayParcels(SCHEDULER.sortedByPriorityThenDeadline(), "SORTED BY PRIORITY, THEN DEADLINE"); break;
                case 5: showAreaPlan(); break;
                case 6: showOverdue(); break;
                case 7: updateParcel(); break;
                case 8: removeParcel(); break;
                case 9: searchParcel(); break;
                case 10: updateStatus(); break;
                case 0: running = false; System.out.println("Thank you for using the Parcel Management System."); break;
                default: System.out.println("Invalid choice.");
            }
            if (running) pause();
        }
    }


    private static void chooseStartingData() {
        int loaded = loadSampleData("sample_parcels.csv");
        if (loaded > 0) {
            System.out.println("\n" + loaded + " sample parcels loaded successfully from sample_parcels.csv.");
        } else {
            System.out.println("\nNo sample parcels were loaded. Check that sample_parcels.csv is in the same folder as the Java files.");
        }
        System.out.println("You can add your own parcels at any time using option 1.");
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ----------------");
        System.out.println("1.  Add New Parcel");
        System.out.println("2.  View All Parcels");
        System.out.println("3.  Sort by Delivery Deadline (Merge Sort)");
        System.out.println("4.  Sort by Priority (Counting Sort)");
        System.out.println("5.  View Delivery Schedule by Area");
        System.out.println("6.  View Overdue Parcels");
        System.out.println("7.  Update Parcel Information");
        System.out.println("8.  Remove Parcel");
        System.out.println("9.  Search Parcel by ID");
        System.out.println("10. Update Delivery Status");
        System.out.println("0.  Exit");
        System.out.println("-------------------------------------------");
    }


    private static int loadSampleData(String fileName) {
        int loaded = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                if (firstLine && line.toLowerCase().startsWith("parcelid,")) {
                    firstLine = false;
                    continue;
                }
                firstLine = false;
                String[] fields = line.split(",", -1);
                if (fields.length != 6) {
                    System.out.println("Skipping invalid dataset row: " + line);
                    continue;
                }
                try {
                    Parcel parcel = new Parcel(
                            fields[0].trim(),
                            fields[1].trim(),
                            fields[2].trim(),
                            LocalDateTime.parse(fields[3].trim(), DATE_FORMAT),
                            Priority.valueOf(fields[4].trim().toUpperCase()),
                            DeliveryStatus.valueOf(fields[5].trim().toUpperCase())
                    );
                    if (SCHEDULER.add(parcel)) loaded++;
                    else System.out.println("Skipping duplicate parcel ID: " + fields[0]);
                } catch (RuntimeException ex) {
                    System.out.println("Skipping invalid dataset row: " + line);
                }
            }
        } catch (IOException ex) {
            System.out.println("Could not read " + fileName + ". " + ex.getMessage());
        }
        return loaded;
    }

    private static void addParcel() {
        System.out.println("\nADD NEW PARCEL");
        String id = readNonEmpty("Parcel ID: ");
        if (SCHEDULER.findById(id) != null) { System.out.println("That parcel ID already exists."); return; }
        Parcel parcel = new Parcel(id, readNonEmpty("Recipient name: "), readNonEmpty("Destination area: "),
                readDateTime(), readPriority(), readStatus());
        System.out.println(SCHEDULER.add(parcel) ? "Parcel added successfully." : "Unable to add parcel.");
    }

    private static void updateParcel() {
        String id = readNonEmpty("Enter parcel ID to update: ");
        Parcel old = SCHEDULER.findById(id);
        if (old == null) { System.out.println("Parcel not found."); return; }
        System.out.println("Current details: " + old);
        String recipient = readNonEmpty("New recipient name: ");
        String area = readNonEmpty("New destination area: ");
        LocalDateTime deadline = readDateTime();
        Priority priority = readPriority();
        DeliveryStatus status = readStatus();
        System.out.println(SCHEDULER.update(id, recipient, area, deadline, priority, status)
                ? "Parcel information updated." : "Update failed.");
    }

    private static void removeParcel() {
        String id = readNonEmpty("Enter parcel ID to remove: ");
        System.out.println(SCHEDULER.remove(id) ? "Parcel removed." : "Parcel not found.");
    }

    private static void searchParcel() {
        String id = readNonEmpty("Enter parcel ID to search: ");
        Parcel parcel = SCHEDULER.findById(id);
        System.out.println(parcel == null ? "Parcel not found." : "\n" + parcel);
    }

    private static void updateStatus() {
        String id = readNonEmpty("Enter parcel ID: ");
        Parcel old = SCHEDULER.findById(id);
        if (old == null) { System.out.println("Parcel not found."); return; }
        System.out.println("Current status: " + old.getStatus());
        DeliveryStatus status = readStatus();
        System.out.println(SCHEDULER.update(id, old.getRecipient(), old.getArea(), old.getDeadline(), old.getPriority(), status)
                ? "Delivery status updated." : "Update failed.");
    }

    private static void showAreaPlan() {
        System.out.println("\nDELIVERY SCHEDULE BY DESTINATION AREA");
        for (Map.Entry<String, List<Parcel>> entry : SCHEDULER.deliveryPlanByArea().entrySet()) {
            System.out.println("\n[" + entry.getKey() + "] - " + entry.getValue().size() + " active parcel(s)");
            displayTable(entry.getValue());
        }
    }

    private static void showOverdue() {
        List<Parcel> overdue = SCHEDULER.overdue(LocalDateTime.now());
        System.out.println("\nOVERDUE PARCELS: " + overdue.size());
        displayTable(overdue);
    }

    private static void displayParcels(List<Parcel> parcels, String heading) {
        System.out.println("\n" + heading + " (" + parcels.size() + ")");
        displayTable(parcels);
    }

    private static void displayTable(List<Parcel> parcels) {
        if (parcels.isEmpty()) { System.out.println("No parcels to display."); return; }
        System.out.printf("%-9s | %-18s | %-15s | %-8s | %-10s | %s%n", "ID", "RECIPIENT", "AREA", "PRIORITY", "STATUS", "DEADLINE");
        System.out.println("----------------------------------------------------------------------------------------------------");
        for (Parcel parcel : parcels) System.out.println(parcel);
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty. Please try again.");
        }
    }

    private static LocalDateTime readDateTime() {
        while (true) {
            System.out.print("Deadline (yyyy-MM-dd HH:mm, e.g. 2026-12-15 14:30): ");
            try { return LocalDateTime.parse(INPUT.nextLine().trim(), DATE_FORMAT); }
            catch (DateTimeParseException ex) { System.out.println("Invalid date/time. Please follow the required format."); }
        }
    }

    private static Priority readPriority() {
        Priority[] values = Priority.values();
        System.out.println("Priority: 1. EXPRESS  2. HIGH  3. STANDARD  4. ECONOMY");
        return Priority.fromNumber(readInt("Choose priority: ", 1, values.length));
    }

    private static DeliveryStatus readStatus() {
        DeliveryStatus[] values = DeliveryStatus.values();
        System.out.println("Status: 1. PENDING  2. IN_TRANSIT  3. DELIVERED");
        return values[readInt("Choose status: ", 1, values.length) - 1];
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(INPUT.nextLine().trim());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    private static void pause() {
        System.out.print("\nPress Enter to return to the menu...");
        INPUT.nextLine();
    }
}
