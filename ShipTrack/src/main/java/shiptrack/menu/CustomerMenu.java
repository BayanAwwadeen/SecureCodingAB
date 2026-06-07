package shiptrack.menu;

import shiptrack.model.*;
import shiptrack.util.*;
import java.util.ArrayList;
import java.util.Scanner;

public class CustomerMenu {

    public static void showMenu(Scanner input, User currentUser) {
        while (true) {
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. Create Shipment");
            System.out.println("2. Track My Shipments");
            System.out.println("3. Update My Info");
            System.out.println("0. Logout");
            System.out.print("Choose: ");
            String choice = input.nextLine();

            switch (choice) {
                case "1": createShipment(input, currentUser); break;
                case "2": trackShipments(currentUser);        break;
                case "3": updateInfo(input, currentUser);     break;
                case "0": return;
                default:  System.out.println("Invalid choice.");
            }
        }
    }

    static void createShipment(Scanner input, User currentUser) {
        System.out.println("\n--- Create Shipment ---");

       
        String destination;
        while (true) {
            System.out.print("Destination: ");
            destination = input.nextLine().trim();
            String err = InputValidator.validateDestination(destination);
            if (err == null) break;
            System.out.println(err);
        }

        Shipment s = new Shipment();
        s.shipmentId  = IdGenerator.generateShipmentId();
        s.customerId  = currentUser.id;
        s.driverId    = "NONE";
        s.destination = destination;
        s.status      = ShipmentStatus.PENDING;

        FileStore.writeLine(FileStore.SHIPS_FILE, s.toLine());
        System.out.println("Shipment created! ID: " + s.shipmentId);
    }

    static void trackShipments(User currentUser) {
        System.out.println("\n--- My Shipments ---");
        ArrayList<Shipment> all = FileStore.loadShipments();
        boolean found = false;
        for (Shipment s : all) {
            if (s.customerId.equals(currentUser.id)) {
                System.out.println("ID: " + s.shipmentId + " | Destination: " + s.destination
                        + " | Status: " + s.status + " | Driver: " + s.driverId);
                found = true;
            }
        }
        if (!found) System.out.println("No shipments found.");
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