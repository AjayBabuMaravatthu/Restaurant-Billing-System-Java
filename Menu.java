import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

/** Stores all menu items in a HashMap (key = item number). */
public class Menu {
    private final Map<Integer, MenuItem> items = new HashMap<>();

    public Menu() {
        loadDefaultMenu();
    }

    private void loadDefaultMenu() {
        add(new Starter(101, "Veg Spring Rolls", 120.00));
        add(new Starter(102, "Paneer Tikka", 180.00));
        add(new Starter(103, "Chicken 65", 200.00));
        add(new MainCourse(201, "Veg Biryani", 160.00));
        add(new MainCourse(202, "Chicken Biryani", 220.00));
        add(new MainCourse(203, "Butter Naan", 40.00));
        add(new MainCourse(204, "Paneer Butter Masala", 210.00));
        add(new Dessert(301, "Gulab Jamun", 70.00));
        add(new Dessert(302, "Ice Cream", 80.00));
        add(new Beverage(401, "Masala Tea", 30.00));
        add(new Beverage(402, "Cold Coffee", 90.00));
        add(new Beverage(403, "Fresh Lime Soda", 60.00));
    }

    public void add(MenuItem item) {
        items.put(item.getId(), item);
    }

    /** Returns the item or throws InvalidItemException if the number is not on the menu. */
    public MenuItem getItem(int id) throws InvalidItemException {
        MenuItem item = items.get(id);
        if (item == null) {
            throw new InvalidItemException("Item number " + id + " is not on the menu.");
        }
        return item;
    }

    public void display() {
        System.out.println();
        System.out.println("==================== MENU ====================");
        System.out.printf("%-6s %-26s %-12s %s%n", "No.", "Item", "Category", "Price");
        System.out.println("----------------------------------------------");
        // TreeSet keeps the item numbers in sorted order for display
        for (int id : new TreeSet<>(items.keySet())) {
            System.out.println(items.get(id));   // polymorphic toString()
        }
        System.out.println("==============================================");
    }
}
