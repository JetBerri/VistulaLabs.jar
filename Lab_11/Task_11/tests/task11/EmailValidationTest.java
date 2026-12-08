package task11;

import org.junit.jupiter.api.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EmailValidationTest {

    @Test
    void shouldValidateEmailAddresses() {
        Pattern pattern = Pattern.compile("[\\w.+-]+@[a-zA-Z0-9]+(\\.[a-zA-Z0-9]+)*\\.[a-zA-Z]{2,}");

        Matcher matcher = pattern.matcher("test@example.com");
        assertTrue(matcher.matches());

        matcher = pattern.matcher("test@stu.vistula.edu.pl");
        assertTrue(matcher.matches());

        matcher = pattern.matcher("test@examplecom");
        assertFalse(matcher.matches());

        matcher = pattern.matcher("test@vistula..pl");
        assertFalse(matcher.matches());
    }
}
