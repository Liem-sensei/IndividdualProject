package IndividualProject;

public class MenuItem {

    private static int counter = 1;
    private int id;
    private String name;
    private double price;
    private String category; 

    public MenuItem(String name, double price, String category) {
        this.id = counter++;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return String.format("ItemID:%d | %s | %s | %.2f VND", id, name, category, price);
    }
}
