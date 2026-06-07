package shiptrack.menu;

import shiptrack.model.*;
import shiptrack.util.*;
import java.util.ArrayList;
import java.util.Scanner;

public class DeliveryMenu {

    public static void showMenu(Scanner input, User currentUser) {
        while (true) {
            System.out.println("\n===== DELIVERY MENU =====");
            System.out.println("1. View My Assigned Shipments");
            System.out.println("2. Update Shipment Status");
            System.out.println("0. Logout");
            System.out.print("Choose: ");
            String choice = input.nextLine();

            switch (choice) {
                case "1": viewAssigned(currentUser);        break;
                case "2": updateStatus(input, currentUser); break;
                case "0": return;
                default:  System.out.println("Invalid choice.");
            }
        }
    }

    static void viewAssigned(User currentUser) {
        System.out.println("\n--- My Assigned Shipments ---");
        ArrayList<Shipment> all = FileStore.loadShipments();
        boolean found = false;
        for (Shipment s : all) {
            if (s.driverId.equals(currentUser.id)) {
                System.out.println("ID: " + s.shipmentId + " | Destination: " + s.destination
                        + " | Status: " + s.status);
                found = true;
            }
        }
        if (!found) System.out.println("No assigned shipments.");
    }

    static void updateStatus(Scanner input, User currentUser) {
        System.out.println("\n--- Update Shipment Status ---");

        
        Shipment target = null;
        while (true) {
            System.out.print("Shipment ID: ");
            String shipId = input.nextLine().trim();
            if (shipId.isEmpty()) { System.out.println("Shipment ID cannot be empty."); continue; }
            for (Shipment s : FileStore.loadShipments()) {
                if (s.shipmentId.equals(shipId) && s.driverId.equals(currentUser.id)) {
                    target = s;
                    break;
                }
            }
            if (target == null) {
                System.out.println("Shipment not found or not assigned to you. Try again.");
                continue;
            }
            break;}

        
        while (true) {
            System.out.println("Allowed statuses: picked up, in transit, delivered");
            System.out.print("New status: ");
            String status = input.nextLine().trim().toLowerCase();
            if (!status.equals(ShipmentStatus.PICKED_UP)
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
}