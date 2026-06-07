package shiptrack.model;

public class LoginResult {

    private boolean success;
    private String message;
    private User user;

    public LoginResult(boolean success, String message, User user) {
        this.success = success;
        this.message = message;
        this.user    = user;
    }

    public boolean isSuccess()          { return success; }
    public void    setSuccess(boolean s){ this.success = s; }
    public String  getMessage()         { return message; }
    public void    setMessage(String m) { this.message = m; }
    public User    getUser()            { return user; }
    public void    setUser(User u)      { this.user = u; }
}
