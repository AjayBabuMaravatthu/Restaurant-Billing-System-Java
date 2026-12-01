/** Thrown when the quantity entered is zero, negative, too large or not a number. */
public class InvalidQuantityException extends Exception {
    public InvalidQuantityException(String message) {
        super(message);
    }
}
