package shiptrack.model;

public class User {
    public String id;
    public String name;
    public String customerIdNumber;
    public String contact;
    public String username;
    public String role;
    public String passwordHash;
    public boolean locked;
    public int failedAttempts;

    // Save to file: id|name|customerIdNumber|contact|username|role|passwordHash|locked|failedAttempts
    public String toLine() {
        return id + "|" + name + "|" + (customerIdNumber != null ? customerIdNumber : "") + "|"
                + contact + "|" + username + "|" + role + "|" + passwordHash + "|" + locked + "|" + failedAttempts;
    }

   
    public static User fromLine(String line) {
        try {
            String[] p = line.split("\\|");
            User u = new User();
            u.id               = p[0];
            u.name             = p[1];
            u.customerIdNumber = p.length > 2 ? p[2] : "";
            u.contact          = p.length > 3 ? p[3] : "";
            u.username         = p.length > 4 ? p[4] : "";
            u.role             = p.length > 5 ? p[5] : "";
            u.passwordHash     = p.length > 6 ? p[6] : "";
            u.locked           = p.length > 7 && Boolean.parseBoolean(p[7]);
            u.failedAttempts   = p.length > 8 ? Integer.parseInt(p[8]) : 0;
            return u;
        } catch (Exception e) {
            System.out.println("Warning: could not parse user line: " + line);
            return null; 
        }
    }
}
