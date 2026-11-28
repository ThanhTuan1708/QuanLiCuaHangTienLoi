package ui.forms;

import java.awt.Font;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import dao.SanPham_DAO;
import entity.SanPham;

public class TopSanPhamDialog extends JDialog {
    private static final long serialVersionUID = 1L;

    public TopSanPhamDialog(JFrame parent) {
        super(parent, "Top 5 Sản Phẩm Bán Chạy", true);
        setSize(600, 400);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Main panel with BorderLayout
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10)); // Padding for main panel

        // Title label
        JLabel titleLabel = new JLabel("Top 5 Sản Phẩm Bán Chạy");
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(titleLabel, java.awt.BorderLayout.NORTH);

        // Content panel for table
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new java.awt.BorderLayout());
        contentPanel.setBorder(new TitledBorder("Danh Sách Sản Phẩm")); // Titled border

        // Table setup
        String[] columnNames = {"Mã SP", "Tên SP", "Giá Bán", "Số Lượng Bán"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Dialog", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.setAutoCreateRowSorter(true); // Enable sorting
        table.setBorder(new EmptyBorder(5, 5, 5, 5));

        SanPham_DAO spDAO = new SanPham_DAO();
        try {
            List<SanPham> dsSanPham = spDAO.getTop5SanPhamMuaNhieuNhat();
            if (dsSanPham == null || dsSanPham.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Không có sản phẩm nào trong danh sách!", 
                    "Thông báo", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                for (SanPham sp : dsSanPham) {
                    Object[] rowData = {
                        sp.getMaSP(),
                        sp.getTenSP(),
                        String.format("%,.2f", sp.getGiaBan()), // Format price
                        sp.getTongSoLuong()
                    };
                    tableModel.addRow(rowData);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi khi tải danh sách sản phẩm: " + e.getMessage(), 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
        }

        // Scroll pane for table
        JScrollPane scrollPane = new JScrollPane(table);
        contentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);
        panel.add(contentPanel, java.awt.BorderLayout.CENTER);

        add(panel);
    }
}