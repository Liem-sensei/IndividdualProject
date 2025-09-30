package IndividualProject;

import java.util.ArrayList;

import java.util.ArrayList;

public class KhachHang extends Person {

    private static int counter = 1;
    private ArrayList<ThuCung> pets = new ArrayList<>();

    public KhachHang(String name, String phone) {
        super(counter++, name, phone);
    }

    public void addPet(ThuCung p) {
        pets.add(p);
    }

    public ArrayList<ThuCung> getPets() {
        return pets;
    }

    @Override
    public String toString() {
        return String.format("KH - %s | Số thú: %d", super.toString(), pets.size());
    }
}
