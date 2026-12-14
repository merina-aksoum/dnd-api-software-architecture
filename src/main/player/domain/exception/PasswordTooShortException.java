package player.domain.exception;

public class PasswordTooShortException extends InvalidPasswordException {
    public PasswordTooShortException() {
        super("Password is too short.");
    }
}
