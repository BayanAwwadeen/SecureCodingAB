package shiptrack.model;

public class PasswordPolicy {
    public int minLength        = 8;
    public int minUppercase     = 1;
    public int minLowercase     = 1;
    public int minDigits        = 1;
    public int minSpecial       = 1;
    public int maxLoginAttempts = 3;

    // Save to file
    public String toLine() {
        return minLength + "|" + minUppercase + "|" + minLowercase + "|"
                + minDigits + "|" + minSpecial + "|" + maxLoginAttempts;
    }

 
    public static PasswordPolicy fromLine(String line) {
        try {
            String[] p = line.split("\\|");
            PasswordPolicy pp = new PasswordPolicy();
            pp.minLength        = Integer.parseInt(p[0]);
            pp.minUppercase     = Integer.parseInt(p[1]);
            pp.minLowercase     = Integer.parseInt(p[2]);
            pp.minDigits        = Integer.parseInt(p[3]);
            pp.minSpecial       = Integer.parseInt(p[4]);
            pp.maxLoginAttempts = Integer.parseInt(p[5]);
            return pp;
        } catch (Exception e) {
            System.out.println("Warning: policy file corrupted, using defaults.");
            return new PasswordPolicy(); 
        }
    }
}
