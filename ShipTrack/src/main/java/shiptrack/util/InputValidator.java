package shiptrack.util;


public class InputValidator {

    // Name: 2–50 letters/spaces only
    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty())
            return "Name cannot be empty.";
        if (name.trim().length() < 2 || name.trim().length() > 50)
            return "Name must be between 2 and 50 characters.";
        if (!name.trim().matches("[a-zA-Z ]+"))
            return "Name may only contain letters and spaces.";
        return null;
    }

    // Contact: digits only, 7–15 chars 
    public static String validateContact(String contact) {
        if (contact == null || contact.trim().isEmpty())
            return "Contact cannot be empty.";
        if (!contact.trim().matches("\\d{7,15}"))
            return "Contact must be 7–15 digits (numbers only).";
        return null;
    }

    // Username: 3–30 alphanumeric + underscore, no spaces
    public static String validateUsername(String username) {
        if (username == null || username.trim().isEmpty())
            return "Username cannot be empty.";
        if (username.trim().length() < 3 || username.trim().length() > 30)
            return "Username must be 3–30 characters.";
        if (!username.trim().matches("[a-zA-Z0-9_]+"))
            return "Username may only contain letters, digits, and underscores.";
        return null;
    }

    // ID number: 5–20 alphanumeric characters
    public static String validateIdNumber(String idNumber) {
        if (idNumber == null || idNumber.trim().isEmpty())
            return "ID number cannot be empty.";
        if (!idNumber.trim().matches("[a-zA-Z0-9]{5,20}"))
            return "ID number must be 5–20 alphanumeric characters.";
        return null;
    }

    // Destination: 2–100 characters, no pipe character 
    public static String validateDestination(String destination) {
        if (destination == null || destination.trim().isEmpty())
            return "Destination cannot be empty.";
        if (destination.trim().length() < 2 || destination.trim().length() > 100)
            return "Destination must be 2–100 characters.";
        if (destination.contains("|"))
            return "Destination must not contain the '|' character.";
        return null;
    }
}
