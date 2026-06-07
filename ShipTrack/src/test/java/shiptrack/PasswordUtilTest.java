package shiptrack;

import shiptrack.util.PasswordUtil;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import shiptrack.model.PasswordPolicy;

public class PasswordUtilTest {

    private static final String STORED_HASH = PasswordUtil.hash("Admin@123");

    // correct password must verify successfully
    @Test
    public void testValidPasswordVerifiesSuccessfully() {
        assertTrue(PasswordUtil.verify("Admin@123", STORED_HASH));
    }

    //  wrong password must be rejected
    @Test
    public void testWrongPasswordFailsVerification() {
        assertFalse(PasswordUtil.verify("wrongpass", STORED_HASH));
    }

    // empty password must be rejected
    @Test
    public void testEmptyPasswordFailsVerification() {
        assertFalse(PasswordUtil.verify("", STORED_HASH));
    }

 
    // password check must be case sensitive
    @Test
    public void testPasswordIsCaseSensitive() {
        assertFalse(PasswordUtil.verify("admin@123", STORED_HASH));
    }

    // hashing same password twice must give same result
    @Test
    public void testHashIsDeterministic() {
        assertEquals(PasswordUtil.hash("Admin@123"), PasswordUtil.hash("Admin@123"));
    }

    //two different passwords must never share the same hash
    @Test
    public void testDifferentPasswordsProduceDifferentHashes() {
        assertNotEquals(PasswordUtil.hash("Admin@123"), PasswordUtil.hash("Admin@124"));
    }
    
 
    
    
    
    
    
        // password too short is rejected
    @Test
    public void testPasswordTooShortIsRejected() {
        assertNotNull(PasswordUtil.checkPolicy("Ab@1", new PasswordPolicy()));
    }

    // no uppercase is rejected
    @Test
    public void testPasswordWithNoUppercaseIsRejected() {
        assertNotNull(PasswordUtil.checkPolicy("admin@123", new PasswordPolicy()));
    }

    // no lowercase is rejected
    @Test
    public void testPasswordWithNoLowercaseIsRejected() {
        assertNotNull(PasswordUtil.checkPolicy("ADMIN@123", new PasswordPolicy()));
    }

    //  no digit is rejected
    @Test
    public void testPasswordWithNoDigitIsRejected() {
        assertNotNull(PasswordUtil.checkPolicy("Admin@abc", new PasswordPolicy()));
    }

    //no special character is rejected
    @Test
    public void testPasswordWithNoSpecialCharIsRejected() {
        assertNotNull(PasswordUtil.checkPolicy("Admin1234", new PasswordPolicy()));
    }
    // spaces only password is rejected
    @Test
    public void testSpacesOnlyPasswordIsRejected() {
        assertEquals("Password cannot be empty.", PasswordUtil.checkPolicy("     ", new PasswordPolicy()));
    }
}