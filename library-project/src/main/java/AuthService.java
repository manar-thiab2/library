public class AuthService {
    public boolean login(String username, String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            SessionManager.getInstance().login();
            return true;
        }
        return false;
    }

    public void logout() {
        SessionManager.getInstance().logout();
    }
}