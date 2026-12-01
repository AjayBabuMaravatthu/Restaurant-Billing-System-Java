/** Thrown when the item number entered does not exist in the menu or order. */
public class InvalidItemException extends Exception {
    public InvalidItemException(String message) {
        super(message);
    }
}
