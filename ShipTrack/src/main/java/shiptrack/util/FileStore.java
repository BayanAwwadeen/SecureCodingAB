package shiptrack.util;

import java.io.*;
import java.util.ArrayList;
import shiptrack.model.*;

public class FileStore {

    public static final String USERS_FILE  = "data/users.txt";
    public static final String SHIPS_FILE  = "data/shipments.txt";
    public static final String POLICY_FILE = "data/policy.txt";

    
    public static void init() {
        new File("data").mkdirs();
        createFile(USERS_FILE);
        createFile(SHIPS_FILE);
        createFile(POLICY_FILE);

        // Default admin account
        if (readLines(USERS_FILE).isEmpty()) {
            User admin = new User();
            admin.id               = "USR0001";
            admin.name             = "System Admin";
            admin.customerIdNumber = "0000000000";
            admin.contact          = "0000000000";
            admin.username         = "admin";
            admin.role             = "ADMIN";
            admin.passwordHash     = PasswordUtil.hash("Admin@123");
            admin.locked           = false;
            admin.failedAttempts   = 0;
            writeLine(USERS_FILE, admin.toLine());

        }

        // Default password policy
        if (readLines(POLICY_FILE).isEmpty()) {
            writeLine(POLICY_FILE, new PasswordPolicy().toLine());
        }
    }

    private static void createFile(String path) {
        try {
            new File(path).createNewFile();
        } catch (IOException e) {
            System.out.println("Warning: could not create file: " + path);
        }
    }

    // Read all lines from a file
    public static ArrayList<String> readLines(String path) {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null)
                if (!line.trim().isEmpty()) lines.add(line.trim());
        } catch (IOException ignored) {}
        return lines;
    }

    // Append one line to a file
    public static void writeLine(String path, String text) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path, true))) {
            w.write(text);
            w.newLine();
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }
    }

    // Overwrite entire file with list of lines
    public static void overwrite(String path, ArrayList<String> lines) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path, false))) {
            for (String line : lines) { w.write(line); w.newLine(); }
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }
    }

    // USER helpers
    public static ArrayList<User> loadUsers() {
        ArrayList<User> list = new ArrayList<>();
        for (String line : readLines(USERS_FILE)) {
            User u = User.fromLine(line);
            if (u != null) list.add(u); 
        }
        return list;
    }

    public static void saveUsers(ArrayList<User> users) {
        ArrayList<String> lines = new ArrayList<>();
        for (User u : users) lines.add(u.toLine());
        overwrite(USERS_FILE, lines);
    }

    public static User findByUsername(String username) {
        for (User u : loadUsers())
            if (u.username.equalsIgnoreCase(username)) return u;
        return null;
    }

    public static User findById(String id) {
        for (User u : loadUsers())
            if (u.id.equals(id)) return u;
        return null;
    }

    public static void updateUser(User updated) {
        ArrayList<User> users = loadUsers();
        for (int i = 0; i < users.size(); i++)
            if (users.get(i).id.equals(updated.id)) { users.set(i, updated); break; }
        saveUsers(users);
    }

    public static void deleteUser(String id) {
        ArrayList<User> users = loadUsers();
        users.removeIf(u -> u.id.equals(id));
        saveUsers(users);
    }

    // SHIPMENT helpers
    public static ArrayList<Shipment> loadShipments() {
        ArrayList<Shipment> list = new ArrayList<>();
        for (String line : readLines(SHIPS_FILE)) {
            Shipment s = Shipment.fromLine(line);
            if (s != null) list.add(s); 
        }
        return list;
    }

    public static void saveShipments(ArrayList<Shipment> shipments) {
        ArrayList<String> lines = new ArrayList<>();
        for (Shipment s : shipments) lines.add(s.toLine());
        overwrite(SHIPS_FILE, lines);
    }

    public static void updateShipment(Shipment updated) {
        ArrayList<Shipment> list = loadShipments();
        for (int i = 0; i < list.size(); i++)
            if (list.get(i).shipmentId.equals(updated.shipmentId)) { list.set(i, updated); break; }
        saveShipments(list);
    }

    // POLICY helpers
    public static PasswordPolicy loadPolicy() {
        ArrayList<String> lines = readLines(POLICY_FILE);
        if (lines.isEmpty()) return new PasswordPolicy();
        return PasswordPolicy.fromLine(lines.get(0));
    }

    public static void savePolicy(PasswordPolicy policy) {
        ArrayList<String> lines = new ArrayList<>();
        lines.add(policy.toLine());
        overwrite(POLICY_FILE, lines);
    }
}
