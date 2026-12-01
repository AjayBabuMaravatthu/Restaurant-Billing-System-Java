import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Builds and prints the final bill for a confirmed order. */
public class Bill {
    private static int counter = 1000;

    private final int billNumber;
    private final Order order;
    private final String dateTime;

    public Bill(Order order) {
        this.billNumber = ++counter;
        this.order = order;
        this.dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
    }

    public double getSubtotal()   { return order.getSubtotal(); }
    public double getTax()        { return order.getTax(); }
    public double getGrandTotal() { return getSubtotal() + getTax(); }

    public void print() {
        String line = "=".repeat(56);
        String dash = "-".repeat(56);

        System.out.println();
        System.out.println(line);
        System.out.println("               TASTY BITES RESTAURANT");
        System.out.println("                  CUSTOMER BILL");
        System.out.println(line);
        System.out.printf("Bill No : %d%n", billNumber);
        System.out.printf("Date    : %s%n", dateTime);
        System.out.println(dash);
        System.out.printf("%-4s %-24s %5s %9s %10s%n", "No.", "Item", "Qty", "Price", "Total");
        System.out.println(dash);

        for (OrderLine l : order.getLines()) {
            System.out.printf("%-4d %-24s %5d %9.2f %10.2f%n",
                    l.getItem().getId(), l.getItem().getName(),
                    l.getQuantity(), l.getItem().getPrice(), l.getAmount());
        }

        System.out.println(dash);
        System.out.printf("%-42s %10.2f%n", "Subtotal", getSubtotal());
        System.out.printf("%-42s %10.2f%n", "Tax (5% food, 12% beverages)", getTax());
        System.out.println(dash);
        System.out.printf("%-42s %10.2f%n", "GRAND TOTAL (Rs.)", getGrandTotal());
        System.out.println(line);
        System.out.println("        Thank you! Please visit again.");
        System.out.println(line);
    }
}
