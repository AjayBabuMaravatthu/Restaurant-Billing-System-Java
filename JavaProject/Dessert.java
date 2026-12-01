public class Dessert extends MenuItem {
    public Dessert(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public String getCategory() {
        return "Dessert";
    }
}
