package shiptrack.menu;

import shiptrack.model.*;
import shiptrack.util.*;
import java.util.ArrayList;
import java.util.Scanner;

public class DispatcherMenu {

    public static void showMenu(Scanner input, User currentUser) {
        while (true) {
            System.out.println("\n===== DISPATCHER MENU =====");
            System.out.println("1. View All Shipments");
            System.out.println("2. Assign Driver to Shipment");
            System.out.println("3. Update Shipment Status");
            System.out.println("4. Update My Info");
            System.out.println("0. Logout");
            System.out.print("Choose: ");
            String choice = input.nextLine();

            switch (choice) {
                case "1": viewShipments();                break;
                case "2": assignDriver(input);            break;
                case "3": updateStatus(input);            break;
                case "4": updateInfo(input, currentUser); break;
                case "0": return;
                default:  System.out.println("Invalid choice.");
            }
        }
    }

    static void viewShipments() {
        System.out.println("\n--- All Shipments ---");
        ArrayList<Shipment> list = FileStore.loadShipments();
        if (list.isEmpty()) { System.out.println("No shipments."); return; }
        for (Shipment s : list)
            System.out.println("ID: " + s.shipmentId + " | Customer: " + s.customerId
                    + " | Destination: " + s.destination + " | Status: " + s.status
                    + " | Driver: " + s.driverId);
    }

    static void assignDriver(Scanner input) {
        System.out.println("\n--- Assign Driver ---");

        
        String shipId;
        Shipment target = null;
        while (true) {
            System.out.print("Shipment ID: ");
            shipId = input.nextLine().trim();
            if (shipId.isEmpty()) { System.out.println("Shipment ID cannot be empty."); continue; }
            for (Shipment s : FileStore.loadShipments()) {
                if (s.shipmentId.equals(shipId)) { target = s; break; }
            }
            if (target == null) { System.out.println("Shipment not found. Try again."); continue; }
            break;
        }

        
        while (true) {
            System.out.print("Driver user ID: ");
            String driverId = input.nextLine().trim();
            if (driverId.isEmpty()) { System.out.println("Driver ID cannot be empty."); continue; }
            User driver = FileStore.findById(driverId);
            if (driver == null || !driver.role.equals("DELIVERY")) {
                System.out.println("Delivery personnel not found. Try again.");
                continue;
            }
            target.driverId = driverId;
            target.status   = ShipmentStatus.ASSIGNED;
            FileStore.updateShipment(target);
            System.out.println("Driver assigned.");
            return;
        }
    }

    static void updateStatus(Scanner input) {
        System.out.println("\n--- Update Shipment Status ---");

        
        Shipment target = null;
        while (true) {
            System.out.print("Shipment ID: ");
            String shipId = input.nextLine().trim();
            if (shipId.isEmpty()) { System.out.println("Shipment ID cannot be empty."); continue; }
            for (Shipment s : FileStore.loadShipments()) {
                if (s.shipmentId.equals(shipId)) { target = s; break; }
            }
            if (target == null) { System.out.println("Shipment not found. Try again."); continue; }
            break;
        }

        
        while (true) {
            System.out.println("Allowed statuses: pending, assigned, in transit, delivered");
            System.out.print("New status: ");
            String status = input.nextLine().trim().toLowerCase();
            if (!status.equals(ShipmentStatus.PENDING)
                    && !status.equals(ShipmentStatus.ASSIGNED)
                    && !status.equals(ShipmentStatus.IN_TRANSIT)
                    && !status.equals(ShipmentStatus.DELIVERED)) {
                System.out.println("Invalid status. Please enter one of the allowed values.");
                continue;
            }
            target.status = status;
            FileStore.updateShipment(target);
            System.out.println("Status updated.");
            return;
        }
    }

    static void updateInfo(Scanner input, User u) {
        System.out.println("\n--- Update My Info ---");

        
        while (true) {
            System.out.print("New name (" + u.name + "): ");
            String name = input.nextLine().trim();
            if (name.isEmpty()) break; 
            String err = InputValidator.validateName(name);
            if (err != null) { System.out.println(err); continue; }
            u.name = name;
            break;
        }

        
        while (true) {
            System.out.print("New contact (" + u.contact + "): ");
            String contact = input.nextLine().trim();
            if (contact.isEmpty()) break; 
            String err = InputValidator.validateContact(contact);
            if (err != null) { System.out.println(err); continue; }
            u.contact = contact;
            break;
        }

        FileStore.updateUser(u);
        System.out.println("Info updated.");
    }
}