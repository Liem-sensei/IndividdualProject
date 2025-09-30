package IndividualProject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ThuCungFrame extends JFrame {
    private QuanLy quanLy;
    private DefaultTableModel model;
    private JTable table;

    public ThuCungFrame(QuanLy ql) {
        this.quanLy = ql;
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("Quản lý Thú cưng");
        setSize(600,400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new Object[]{"ID","Name","Type","OwnerId"},0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);

        JPanel input = new JPanel(new GridLayout(1,6,5,5));
        JTextField txtName = new JTextField();
        JTextField txtType = new JTextField();
        JTextField txtOwnerId = new JTextField();
        JButton btnAdd = new JButton("Thêm");
        JButton btnDelete = new JButton("Xóa");
        JButton btnClose = new JButton("Đóng");

        input.add(new JLabel("Tên:")); input.add(txtName);
        input.add(new JLabel("Loại:")); input.add(txtType);
        input.add(new JLabel("Mã chủ:")); input.add(txtOwnerId);

        JPanel bottom = new JPanel();
        bottom.add(btnAdd); bottom.add(btnDelete); bottom.add(btnClose);

        btnAdd.addActionListener(e -> {
            String name = txtName.getText().trim();
            String type = txtType.getText().trim();
            String owner = txtOwnerId.getText().trim();
            if(!name.isEmpty() && !owner.isEmpty()){
                try {
                    quanLy.addPet(name, type, Integer.parseInt(owner));
                    loadData();
                    txtName.setText(""); txtType.setText(""); txtOwnerId.setText("");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Mã chủ phải là số nguyên");
                }
            } else JOptionPane.showMessageDialog(this, "Nhập tên và mã chủ");
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row >= 0) {
                int id = Integer.parseInt(model.getValueAt(row,0).toString());
                quanLy.removePet(id);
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
        for (ThuCung t : quanLy.getPets()) {
            model.addRow(new Object[]{t.getId(), t.getName(), t.getType(), t.getOwnerId()});
        }
    }
}
