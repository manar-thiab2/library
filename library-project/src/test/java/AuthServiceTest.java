import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

    private final AuthService authService = new AuthService();
    private final SessionManager session = SessionManager.getInstance();

    @AfterEach
    void tearDown() {
        authService.logout(); // تنظيف بعد كل اختبار
    }

    @Test
    void testValidLogin() {
        System.out.println("✅ Testing valid login (admin / admin123)");
        boolean result = authService.login("admin", "admin123");
        assertTrue(result, "Login should return true for valid credentials");
        assertTrue(session.isLoggedIn(), "Session should be active after login");
        System.out.println("✅ Login successful!");
    }

    @Test
    void testInvalidPassword() {
        System.out.println("✅ Testing invalid password");
        boolean result = authService.login("admin", "wrongpassword");
        assertFalse(result, "Login should return false for invalid password");
        assertFalse(session.isLoggedIn(), "Session should remain inactive");
        System.out.println("✅ Login correctly rejected");
    }

    @Test
    void testInvalidUsername() {
        System.out.println("✅ Testing invalid username");
        boolean result = authService.login("wronguser", "admin123");
        assertFalse(result, "Login should return false for invalid username");
        assertFalse(session.isLoggedIn(), "Session should remain inactive");
        System.out.println("✅ Login correctly rejected");
    }

    @Test
    void testLogout() {
        System.out.println("✅ Testing logout functionality");
        authService.login("admin", "admin123");
        assertTrue(session.isLoggedIn(), "Session should be active before logout");
        
        authService.logout();
        assertFalse(session.isLoggedIn(), "Session should be inactive after logout");
        System.out.println("✅ Logout successful!");
    }
}