package IndividualProject;

import java.awt.MenuItem;
import java.util.ArrayList;

public class HoaDon {

    private static int counter = 1;
    private int id;
    private int customerId;
    private ArrayList<MenuItem> items = new ArrayList<>();

    public HoaDon(int customerId) {
        this.id = counter++;
        this.customerId = customerId;
    }

    public void addItem(MenuItem m) {
        items.add(m);
    }

    public double getTotal() {
        double s = 0;
        for (MenuItem m : items) {
            s += m.getPrice();
        }
        return s;
    }

    public int getId() {
        return id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HoaDonID:").append(id).append(" | KhachID:").append(customerId).append("\n");
        for (MenuItem m : items) {
            sb.append(" - ").append(m.toString()).append("\n");
        }
        sb.append(String.format("==> Tổng: %.2f VND", getTotal()));
        return sb.toString();
    }
}
