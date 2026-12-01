/** One line of an order: a menu item and the quantity ordered. */
public class OrderLine {
    private final MenuItem item;
    private int quantity;

    public OrderLine(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public MenuItem getItem()  { return item; }
    public int getQuantity()   { return quantity; }

    public void addQuantity(int qty)    { quantity += qty; }
    public void reduceQuantity(int qty) { quantity -= qty; }

    public double getAmount() {
        return item.getPrice() * quantity;
    }

    /** Tax uses the item's own rate, so beverages and food are taxed differently. */
    public double getTax() {
        return getAmount() * item.getTaxRate();
    }
}
