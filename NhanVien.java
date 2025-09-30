package IndividualProject;

public class NhanVien extends Person {

    private static int counter = 1;
    private String role;

    public NhanVien(String name, String phone, String role) {
        super(counter++, name, phone);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return String.format("NV - %s | Vai trò: %s", super.toString(), role);
    }
}
