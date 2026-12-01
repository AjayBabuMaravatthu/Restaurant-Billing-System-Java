import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** The current order: an ArrayList of OrderLine objects. */
public class Order {
    private static final int MAX_QUANTITY = 50;
    private final List<OrderLine> lines = new ArrayList<>();

    private void checkQuantity(int quantity) throws InvalidQuantityException {
        if (quantity <= 0) {
            throw new InvalidQuantityException("Quantity must be at least 1.");
        }
        if (quantity > MAX_QUANTITY) {
            throw new InvalidQuantityException("Quantity cannot be more than " + MAX_QUANTITY + " per item.");
        }
    }

    private OrderLine findLine(int itemId) {
        for (OrderLine line : lines) {
            if (line.getItem().getId() == itemId) {
                return line;
            }
        }
        return null;
    }

    /** Adds an item. If it is already in the order, the quantity is increased. */
    public void addItem(MenuItem item, int quantity) throws InvalidQuantityException {
        checkQuantity(quantity);
        OrderLine existing = findLine(item.getId());
        if (existing == null) {
            lines.add(new OrderLine(item, quantity));
        } else {
            if (existing.getQuantity() + quantity > MAX_QUANTITY) {
                throw new InvalidQuantityException("Total quantity for this item cannot exceed " + MAX_QUANTITY + ".");
            }
            existing.addQuantity(quantity);
        }
    }

    /** Removes the given quantity of an item; the line disappears when the quantity reaches zero. */
    public void removeItem(int itemId, int quantity) throws InvalidItemException, InvalidQuantityException {
        OrderLine line = findLine(itemId);
        if (line == null) {
            throw new InvalidItemException("Item number " + itemId + " is not in your order.");
        }
        checkQuantity(quantity);
        if (quantity > line.getQuantity()) {
            throw new InvalidQuantityException("You only ordered " + line.getQuantity() + " of this item.");
        }
        line.reduceQuantity(quantity);
        if (line.getQuantity() == 0) {
            Iterator<OrderLine> it = lines.iterator();
            while (it.hasNext()) {
                if (it.next().getItem().getId() == itemId) {
                    it.remove();
                    break;
                }
            }
        }
    }

    public boolean isEmpty() { return lines.isEmpty(); }

    public List<OrderLine> getLines() { return lines; }

    public double getSubtotal() {
        double total = 0;
        for (OrderLine line : lines) {
            total += line.getAmount();
        }
        return total;
    }

    public double getTax() {
        double total = 0;
        for (OrderLine line : lines) {
            total += line.getTax();
        }
        return total;
    }

    public void display() {
        System.out.println();
        if (lines.isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }
        System.out.println("-------------- CURRENT ORDER --------------");
        System.out.printf("%-6s %-24s %4s %10s%n", "No.", "Item", "Qty", "Amount");
        for (OrderLine line : lines) {
            System.out.printf("%-6d %-24s %4d %10.2f%n",
                    line.getItem().getId(), line.getItem().getName(),
                    line.getQuantity(), line.getAmount());
        }
        System.out.println("-------------------------------------------");
        System.out.printf("Subtotal so far: Rs. %.2f%n", getSubtotal());
    }
}
