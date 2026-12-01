public class MainCourse extends MenuItem {
    public MainCourse(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public String getCategory() {
        return "Main Course";
    }
}
