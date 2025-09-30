package IndividualProject;

import java.util.ArrayList;

public class QuanLy {

    private ArrayList<NhanVien> staff = new ArrayList<>();
    private ArrayList<KhachHang> customers = new ArrayList<>();
    private ArrayList<ThuCung> pets = new ArrayList<>();
    private ArrayList<MenuItem> menu = new ArrayList<>();
    private ArrayList<HoaDon> bills = new ArrayList<>();

    // nhanvien
    public NhanVien addStaff(String name, String phone, String role) {
        NhanVien nv = new NhanVien(name, phone, role);
        staff.add(nv);
        return nv;
    }

    public ArrayList<NhanVien> getStaff() {
        return staff;
    }

    // khachhang
    public KhachHang addCustomer(String name, String phone) {
        KhachHang k = new KhachHang(name, phone);
        customers.add(k);
        return k;
    }

    public KhachHang findCustomerById(int id) {
        for (KhachHang k : customers) {
            if (k.getId() == id) {
                return k;
            }
        }
        return null;
    }

    public ArrayList<KhachHang> getCustomers() {
        return customers;
    }

    // thucung
    public ThuCung addPet(String name, String species, int ownerId) {
        ThuCung p = new ThuCung(name, species, ownerId);
        pets.add(p);
        KhachHang owner = findCustomerById(ownerId);
        if (owner != null) {
            owner.addPet(p);
        }
        return p;
    }

    public ArrayList<ThuCung> getPets() {
        return pets;
    }

    // Menu
    public MenuItem addMenuItem(String name, double price, String category) {
        MenuItem m = new MenuItem(name, price, category);
        menu.add(m);
        return m;
    }

    public MenuItem findMenuItemById(int id) {
        for (MenuItem m : menu) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    public ArrayList<MenuItem> getMenu() {
        return menu;
    }

    // hoadon
    public HoaDon createBill(int customerId) {
        HoaDon h = new HoaDon(customerId);
        bills.add(h);
        return h;
    }

    public ArrayList<HoaDon> getBills() {
        return bills;
    }

    // thongke
    public double getTotalRevenue() {
        double s = 0;
        for (HoaDon h : bills) {
            s += h.getTotal();
        }
        return s;
    }
}
