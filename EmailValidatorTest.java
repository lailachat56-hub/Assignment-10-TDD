import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class EmailValidatorTest {

    private EmailValidator validator;

    @Before
    public void setUp() {
        validator = new EmailValidator();
    }

    @Test
    public void testValidEmail() {
        assertEquals(true,
            validator.isValidEmail("patient@mentcare.com"));
    }

    @Test
    public void testMissingAt() {
        assertEquals(false,
            validator.isValidEmail("patientmentcare.com"));
    }

    @Test
    public void testMissingDomain() {
        assertEquals(false,
            validator.isValidEmail("patient@"));
    }

    @Test
    public void testMissingUsername() {
        assertEquals(false,
            validator.isValidEmail("@mentcare.com"));
    }

    @Test
    public void testMissingExtension() {
        assertEquals(false,
            validator.isValidEmail("patient@mentcare"));
    }

    @Test
    public void testSpaces() {
        assertEquals(false,
            validator.isValidEmail("patient name@mentcare.com"));
    }

    @Test
    public void testEmptyEmail() {
        assertEquals(false,
            validator.isValidEmail(""));
    }

    @Test
    public void testNullEmail() {
        assertEquals(false,
            validator.isValidEmail(null));
    }
}