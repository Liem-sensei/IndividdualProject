package IndividualProject;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private QuanLy quanLy;

    public MainFrame() {
        this.quanLy = new QuanLy();
        initUI();
    }

    private void initUI() {
        setTitle("Quản lý quán - GUI");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel();
        p.setLayout(new GridLayout(2,2,10,10));
        JButton btnStaff = new JButton("Quản lý Nhân viên");
        JButton btnCustomer = new JButton("Quản lý Khách hàng");
        JButton btnPet = new JButton("Quản lý Thú cưng");
        JButton btnBill = new JButton("Quản lý Hóa đơn");

        btnStaff.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> new NhanVienFrame(quanLy).setVisible(true));
        });
        btnCustomer.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> new KhachHangFrame(quanLy).setVisible(true));
        });
        btnPet.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> new ThuCungFrame(quanLy).setVisible(true));
        });
        btnBill.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> new HoaDonFrame(quanLy).setVisible(true));
        });

        p.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));
        p.add(btnStaff);
        p.add(btnCustomer);
        p.add(btnPet);
        p.add(btnBill);

        add(p);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
