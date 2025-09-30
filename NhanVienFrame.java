package IndividualProject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class NhanVienFrame extends JFrame {
    private QuanLy quanLy;
    private DefaultTableModel model;
    private JTable table;

    public NhanVienFrame(QuanLy ql) {
        this.quanLy = ql;
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("Quản lý Nhân viên");
        setSize(600,400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new Object[]{"ID","Name","Phone","Role"},0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);

        JPanel input = new JPanel(new GridLayout(1,6,5,5));
        JTextField txtName = new JTextField();
        JTextField txtPhone = new JTextField();
        JTextField txtRole = new JTextField();
        JButton btnAdd = new JButton("Thêm");
        JButton btnDelete = new JButton("Xóa");
        JButton btnClose = new JButton("Đóng");

        input.add(new JLabel("Tên:")); input.add(txtName);
        input.add(new JLabel("SĐT:")); input.add(txtPhone);
        input.add(new JLabel("Vai trò:")); input.add(txtRole);

        JPanel bottom = new JPanel();
        bottom.add(btnAdd); bottom.add(btnDelete); bottom.add(btnClose);

        btnAdd.addActionListener(e -> {
            String name = txtName.getText().trim();
            String phone = txtPhone.getText().trim();
            String role = txtRole.getText().trim();
            if(!name.isEmpty() && !phone.isEmpty()) {
                quanLy.addStaff(name, phone, role);
                loadData();
                txtName.setText(""); txtPhone.setText(""); txtRole.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Nhập tên và số điện thoại");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row >= 0) {
                String id = model.getValueAt(row,0).toString();
                quanLy.removeStaff(Integer.parseInt(id));
                loadData();
            } else JOptionPane.showMessageDialog(this, "Chọn dòng để xóa");
        });

        btnClose.addActionListener(e -> dispose());

        setLayout(new BorderLayout(5,5));
        add(sp, BorderLayout.CENTER);
        add(input, BorderLayout.NORTH);
        add(bottom, BorderLayout.SOUTH);
    }

    private void loadData() {
        model.setRowCount(0);
        for (NhanVien nv : quanLy.getStaff()) {
            model.addRow(new Object[]{nv.getId(), nv.getName(), nv.getPhone(), nv.getRole()});
        }
    }
}
