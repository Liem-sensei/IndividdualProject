package IndividualProject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KhachHangFrame extends JFrame {
    private QuanLy quanLy;
    private DefaultTableModel model;
    private JTable table;

    public KhachHangFrame(QuanLy ql) {
        this.quanLy = ql;
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("Quản lý Khách hàng");
        setSize(500,350);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new Object[]{"ID","Name","Phone"},0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);

        JPanel input = new JPanel(new GridLayout(1,4,5,5));
        JTextField txtName = new JTextField();
        JTextField txtPhone = new JTextField();
        JButton btnAdd = new JButton("Thêm");
        JButton btnClose = new JButton("Đóng");

        input.add(new JLabel("Tên:")); input.add(txtName);
        input.add(new JLabel("SĐT:")); input.add(txtPhone);

        JPanel bottom = new JPanel();
        bottom.add(btnAdd); bottom.add(btnClose);

        btnAdd.addActionListener(e -> {
            String name = txtName.getText().trim();
            String phone = txtPhone.getText().trim();
            if(!name.isEmpty() && !phone.isEmpty()) {
                quanLy.addCustomer(name, phone);
                loadData();
                txtName.setText(""); txtPhone.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Nhập tên và số điện thoại");
            }
        });

        btnClose.addActionListener(e -> dispose());

        setLayout(new BorderLayout(5,5));
        add(sp, BorderLayout.CENTER);
        add(input, BorderLayout.NORTH);
        add(bottom, BorderLayout.SOUTH);
    }

    private void loadData() {
        model.setRowCount(0);
        for (KhachHang kh : quanLy.getCustomers()) {
            model.addRow(new Object[]{kh.getId(), kh.getName(), kh.getPhone()});
        }
    }
}
