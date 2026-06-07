package shiptrack;

import shiptrack.model.*;
import shiptrack.util.*;
import shiptrack.menu.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        FileStore.init();

        Scanner input =new Scanner(System.in);

        while (true) {

            System.out.println("\n===== SHIPTRACK =====");

            System.out.println("1. Login");

            System.out.println("2. Register as Customer");

            System.out.println("0. Exit");

            System.out.print("Choose: ");

            String choice =input.nextLine();

            switch (choice) {

                case "1":login(input);
                    break;

                case "2":registerCustomer(input);
                    break;

                case "0":System.out.println("Goodbye!");
                    return;

                default:System.out.println("Invalid choice.");
            }
        }
    }

  
    // LOGIN
   
    static void login(Scanner input) {

        System.out.println("\n--- Login ---");

        String username;

        while (true) {

            System.out.print("Username: ");

            username =input.nextLine().trim();

            if (!username.isEmpty())
                break;

            System.out.println("Username is required.");
        }

        
        
        
        String password;

        while (true) {

            System.out.print("Password: ");

            password =input.nextLine();

            if (!password.isEmpty())
                break;

            System.out.println("Password is required.");
        }
        
        
        

        User user =FileStore.findByUsername(username);

        if (user == null) {

            System.out.println("Invalid username or password.");

            return;
        }

        if (user.locked) {

            System.out.println( "Account is locked. Contact admin.");

            return;
        }

        
        
        
        PasswordPolicy policy =FileStore.loadPolicy();

        if (!PasswordUtil.verify(
                password,
                user.passwordHash
        )) {

            user.failedAttempts++;

            int remaining =policy.maxLoginAttempts- user.failedAttempts;

            if (user.failedAttempts>= policy.maxLoginAttempts) {

                user.locked = true;

                System.out.println(  "Too many failed attempts. Account locked." );

            } else {

                System.out.println( "Invalid username or password. "+ remaining+ " attempt(s) remaining.");
            }

            FileStore.updateUser(user);
            return;
        }

        
        
        
        user.failedAttempts = 0;

        FileStore.updateUser(user);

        System.out.println( "Welcome, " + user.name+ "! Role: "+ user.role);

        switch (user.role) {

            case "ADMIN":AdminMenu.showMenu(input, user);
                break;

            case "CUSTOMER":CustomerMenu.showMenu(input, user);
                break;

            case "DISPATCHER":DispatcherMenu.showMenu(input, user);
                break;

            case "DELIVERY":DeliveryMenu.showMenu(input, user);
                break;

            default:System.out.println(
                        "Unknown role."
                );
        }
    }

  
    // REGISTER CUSTOMER
   
    static void registerCustomer(Scanner input) {

        System.out.println("\n--- Customer Registration ---" );

        String name;
        while (true) {

            System.out.print("Name: ");

            name =input.nextLine().trim();

            String err =InputValidator.validateName(name);

            if (err == null)
                break;

            System.out.println(err);
        }

        String idNumber;

        while (true) {

            System.out.print("ID Number: ");

            idNumber =input.nextLine().trim();

            String err =InputValidator.validateIdNumber(idNumber);

            if (err == null)
                break;

            System.out.println(err);
        }

        String contact;

        while (true) {

            System.out.print("Contact: ");

            contact =input.nextLine().trim();

            String err =InputValidator.validateContact(contact);

            if (err == null)
                break;

            System.out.println(err);
        }

        String username;

        while (true) {

            System.out.print("Username: ");

            username =input.nextLine().trim();

            String err =InputValidator.validateUsername(username);

            if (err != null) {

                System.out.println(err);

                continue;
            }

            if (FileStore.findByUsername(username) != null) {

                System.out.println("Username already taken.");
                continue;
            }

            break;
        }

        PasswordPolicy policy =FileStore.loadPolicy();

        String password;

        while (true) {

            System.out.print("Password: ");

            password = input.nextLine();

            String err =PasswordUtil.checkPolicy( password, policy);

            if (err == null)
                break;

            System.out.println(err);
        }

        User u = new User();

        u.id =IdGenerator.generateUserId();

        u.name = name;

        u.customerIdNumber =idNumber;

        u.contact =contact;

        u.username =username;

        u.role ="CUSTOMER";

        u.passwordHash =PasswordUtil.hash(password);

        u.locked =false;

        u.failedAttempts =0;

        FileStore.writeLine(FileStore.USERS_FILE,u.toLine());

        System.out.println("Registered successfully! Your ID: " + u.id);
    }
}