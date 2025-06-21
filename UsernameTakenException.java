/**
 * UsernameTakenException.java
 *
 * An exception that is thrown when a username already exists
 *
 * @author Timothy Murray
 *
 * @version November 3 2024
 */
public class UsernameTakenException extends Exception implements UsernameTakenExceptionInterface {
    public UsernameTakenException(String message) {
        super(message);
    }
}