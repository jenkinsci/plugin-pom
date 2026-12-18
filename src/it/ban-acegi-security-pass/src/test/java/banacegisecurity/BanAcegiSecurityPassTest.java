package banacegisecurity;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.Authentication;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BanAcegiSecurityPassTest {
    @Test
    void thisPasses() {
        assertTrue(Authentication.class.isInterface());
    }
}
