public class Beverage extends MenuItem {
    public Beverage(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public String getCategory() {
        return "Beverage";
    }

    /** Beverages are taxed at a higher rate (12%). */
    @Override
    public double getTaxRate() {
        return 0.12;
    }
}
