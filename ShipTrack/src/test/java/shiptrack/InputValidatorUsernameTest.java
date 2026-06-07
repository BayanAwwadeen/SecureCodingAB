package shiptrack;

import shiptrack.util.InputValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


 
public class InputValidatorUsernameTest {

    @Test
    public void testValidUsernameAlphanumericWithUnderscore() {
        
        assertNull(
            InputValidator.validateUsername("ahmad_99"),
            "Valid username with letters, digits, underscore should return null"
        );
    }

    @Test
    public void testValidUsernameExactlyThreeChars() {
        
        assertNull(
            InputValidator.validateUsername("abc"),
            "Username of exactly 3 characters should be valid"
        );
    }

    @Test
    public void testValidUsernameExactlyThirtyChars() {
        
        assertNull(
            InputValidator.validateUsername("a".repeat(30)),
            "Username of exactly 30 characters should be valid"
        );
    }

    
    // EMPTY 
  
    @Test
    public void testNullUsername() {
        assertEquals(
            "Username cannot be empty.",
            InputValidator.validateUsername(null),
            "Null username should return empty-error"
        );
    }

    @Test
    public void testEmptyUsername() {
        assertEquals(
            "Username cannot be empty.",
            InputValidator.validateUsername(""),
            "Empty string username should return empty-error"
        );
    }

    @Test
    public void testSpacesOnlyUsername() {
        assertEquals(
            "Username cannot be empty.",
            InputValidator.validateUsername("     "),
            "Spaces-only username should be treated as empty"
        );
    }

    
    // LENGTH BOUNDARIES
 

    @Test
    public void testTooShortUsernameTwoChars() {
        assertEquals(
            "Username must be 3–30 characters.",
            InputValidator.validateUsername("ab"),
            "2-character username should fail length check"
        );
    }

    @Test
    public void testTooLongUsernameThirtyOneChars() {
        assertEquals(
            "Username must be 3–30 characters.",
            InputValidator.validateUsername("a".repeat(31)),
            "31-character username should fail length check"
        );
    }

  
    // INVALID CHARACTERS
 

    @Test
    public void testUsernameWithSpace() {
        assertEquals(
            "Username may only contain letters, digits, and underscores.",
            InputValidator.validateUsername("ah mad"),
            "Username with a space should fail character check"
        );
    }

    @Test
    public void testUsernameWithAtSymbol() {
        assertEquals(
            "Username may only contain letters, digits, and underscores.",
            InputValidator.validateUsername("ah@mad"),
            "Username with '@' should fail character check"
        );
    }

    @Test
    public void testUsernameWithPipeCharacter() {
       
        assertEquals(
            "Username may only contain letters, digits, and underscores.",
            InputValidator.validateUsername("ah|mad"),
            "Username with '|' (file delimiter) should fail character check"
        );
    }

    @Test
    public void testUsernameWithDash() {
        assertEquals(
            "Username may only contain letters, digits, and underscores.",
            InputValidator.validateUsername("ah-mad"),
            "Username with '-' should fail character check"
        );
    }
}