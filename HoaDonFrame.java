package IndividualProject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HoaDonFrame extends JFrame {
    private QuanLy quanLy;
    private DefaultTableModel model;
    private JTable table;

    public HoaDonFrame(QuanLy ql) {
        this.quanLy = ql;
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("Quản lý Hóa đơn");
        setSize(700,450);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new Object[]{"BillID","Items","Total"},0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);

        JPanel input = new JPanel(new GridLayout(1,6,5,5));
        JTextField txtCustomerId = new JTextField();
        JButton btnCreate = new JButton("Tạo Hóa đơn");
        JButton btnClose = new JButton("Đóng");

        input.add(new JLabel("Mã KH (0=vãng lai):")); input.add(txtCustomerId);

        JPanel bottom = new JPanel();
        bottom.add(btnCreate); bottom.add(btnClose);

        btnCreate.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(txtCustomerId.getText().trim());
                HoaDon hd = quanLy.createBill(cid);
                if(hd != null) {
                    JOptionPane.showMessageDialog(this, "Hóa đơn tạo: " + hd);
                    loadData();
                } else JOptionPane.showMessageDialog(this, "Không thể tạo hóa đơn");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Nhập mã khách hợp lệ");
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
        for (HoaDon hd : quanLy.getBills()) {
            model.addRow(new Object[]{hd.getId(), hd.itemsSummary(), hd.getTotal()});
        }
    }
}
