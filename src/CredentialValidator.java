public class CredentialValidator {
    private static final int MAX_LOGIN_ATTEMPTS = 3;
    private int loginAttempts;

    public CredentialValidator() {
        loginAttempts = 0;
    }

    public boolean validateCredentials(String username, char[] password) {

        loginAttempts++;
        return loginAttempts <= MAX_LOGIN_ATTEMPTS;
    }

    public int getAttemptsLeft() {
        return MAX_LOGIN_ATTEMPTS - loginAttempts;
    }

    public void resetLoginAttempts() {
        loginAttempts = 0;
    }
}
