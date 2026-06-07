package shiptrack.menu;

import shiptrack.model.*;
import shiptrack.util.*;
import java.util.ArrayList;
import java.util.Scanner;

public class AdminMenu {

    public static void showMenu(Scanner input, User currentUser) {
        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Register Dispatcher");
            System.out.println("2. Register Delivery Personnel");
            System.out.println("3. Remove User");
            System.out.println("4. View All Users");
            System.out.println("5. Lock / Unlock Account");
            System.out.println("6. Set Password Policy");
            System.out.println("7. Update My Info");
            System.out.println("0. Logout");
            System.out.print("Choose: ");
            String choice = input.nextLine();

            switch (choice) {
                case "1": registerStaff(input, "DISPATCHER"); break;
                case "2": registerStaff(input, "DELIVERY");   break;
                case "3": removeUser(input);                   break;
                case "4": viewAllUsers();                      break;
                case "5": lockUnlock(input);                   break;
                case "6": setPolicy(input);                    break;
                case "7": updateInfo(input, currentUser);      break;
                case "0": return;
                default:  System.out.println("Invalid choice.");
            }
        }
    }

    static void registerStaff(Scanner input, String role) {
        System.out.println("\n--- Register " + role + " ---");

        
        String name;
        while (true) {
            System.out.print("Name: ");
            name = input.nextLine().trim();
            String err = InputValidator.validateName(name);
            if (err == null) break;
            System.out.println(err);
        }

       
        String idNumber;
        while (true) {
            System.out.print("ID Number: ");
            idNumber = input.nextLine().trim();
            String err = InputValidator.validateIdNumber(idNumber);
            if (err == null) break;
            System.out.println(err);
        }

       
        String contact;
        while (true) {
            System.out.print("Contact: ");
            contact = input.nextLine().trim();
            String err = InputValidator.validateContact(contact);
            if (err == null) break;
            System.out.println(err);
        }

        
        String username;
        while (true) {
            System.out.print("Username: ");
            username = input.nextLine().trim();
            String err = InputValidator.validateUsername(username);
            if (err != null) { System.out.println(err); continue; }
            if (FileStore.findByUsername(username) != null) {
                System.out.println("Username already exists. Try another.");
                continue;
            }
            break;
        }

        
        PasswordPolicy policy = FileStore.loadPolicy();
        String password;
        while (true) {
            System.out.print("Password: ");
            password = input.nextLine();
            String err = PasswordUtil.checkPolicy(password, policy);
            if (err == null) break;
            System.out.println(err);
        }

        User u = new User();
        u.id               = IdGenerator.generateUserId();
        u.name             = name;
        u.customerIdNumber = idNumber;
        u.contact          = contact;
        u.username         = username;
        u.role             = role;
        u.passwordHash     = PasswordUtil.hash(password);
        u.locked           = false;
        u.failedAttempts   = 0;

        FileStore.writeLine(FileStore.USERS_FILE, u.toLine());
        System.out.println(role + " registered! ID: " + u.id);
    }

    static void removeUser(Scanner input) {
        System.out.println("\n--- Remove User ---");
       
        while (true) {
            System.out.print("Enter user ID to remove: ");
            String id = input.nextLine().trim();
            if (id.isEmpty()) { System.out.println("User ID cannot be empty."); continue; }
            if (FileStore.findById(id) == null) { System.out.println("User not found. Try again."); continue; }
            FileStore.deleteUser(id);
            System.out.println("User removed.");
            return;
        }
    }

    static void viewAllUsers() {
        System.out.println("\n--- All Users ---");
        ArrayList<User> users = FileStore.loadUsers();
        if (users.isEmpty()) { System.out.println("No users."); return; }
        for (User u : users) {
            String displayId = (u.role.equals("CUSTOMER") && u.customerIdNumber != null && !u.customerIdNumber.isEmpty())
                    ? (" | ID Number: " + u.customerIdNumber) : "";
            System.out.println("ID: " + u.id + " | Name: " + u.name + displayId
                    + " | Username: " + u.username + " | Role: " + u.role + " | Locked: " + u.locked);
        }
    }

    static void lockUnlock(Scanner input) {
        System.out.println("\n--- Lock / Unlock Account ---");
        
        while (true) {
            System.out.print("Enter user ID: ");
            String id = input.nextLine().trim();
            if (id.isEmpty()) { System.out.println("User ID cannot be empty."); continue; }
            User u = FileStore.findById(id);
            if (u == null) { System.out.println("User not found. Try again."); continue; }
            u.locked = !u.locked;
            u.failedAttempts = 0;
            FileStore.updateUser(u);
            System.out.println("Account is now: " + (u.locked ? "LOCKED" : "UNLOCKED"));
            return;
        }
    }

    static void setPolicy(Scanner input) {
        System.out.println("\n--- Set Password Policy ---");
        PasswordPolicy p = FileStore.loadPolicy();
        System.out.println("Current policy: " + p.toLine());
        
        while (true) {
            try {
                System.out.print("Min length (" + p.minLength + "): ");
                String v = input.nextLine(); if (!v.isEmpty()) p.minLength = Integer.parseInt(v);
                System.out.print("Min uppercase (" + p.minUppercase + "): ");
                v = input.nextLine(); if (!v.isEmpty()) p.minUppercase = Integer.parseInt(v);
                System.out.print("Min lowercase (" + p.minLowercase + "): ");
                v = input.nextLine(); if (!v.isEmpty()) p.minLowercase = Integer.parseInt(v);
                System.out.print("Min digits (" + p.minDigits + "): ");
                v = input.nextLine(); if (!v.isEmpty()) p.minDigits = Integer.parseInt(v);
                System.out.print("Min special chars (" + p.minSpecial + "): ");
                v = input.nextLine(); if (!v.isEmpty()) p.minSpecial = Integer.parseInt(v);
                System.out.print("Max login attempts (" + p.maxLoginAttempts + "): ");
                v = input.nextLine(); if (!v.isEmpty()) p.maxLoginAttempts = Integer.parseInt(v);
                FileStore.savePolicy(p);
                System.out.println("Policy saved.");
                return;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number — please enter digits only. Try again.");
            }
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
            if (contact.isEmpty()) break; // skip = keep current
            String err = InputValidator.validateContact(contact);
            if (err != null) { System.out.println(err); continue; }
            u.contact = contact;
            break;
        }

        FileStore.updateUser(u);
        System.out.println("Info updated.");
    }
}