/**
 * Base class for every dish on the menu.
 * Subclasses give the category name and may change the tax rate (polymorphism).
 */
public abstract class MenuItem {
    private final int id;
    private final String name;
    private final double price;

    public MenuItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId()       { return id; }
    public String getName()  { return name; }
    public double getPrice() { return price; }

    /** Each subclass returns its own category. */
    public abstract String getCategory();

    /** Default tax rate is 5%. Subclasses can override this. */
    public double getTaxRate() {
        return 0.05;
    }

    @Override
    public String toString() {
        return String.format("%-6d %-26s %-12s Rs. %8.2f", id, name, getCategory(), price);
    }
}
