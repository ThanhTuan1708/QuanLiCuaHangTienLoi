package ui.forms;

import java.awt.Font;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import dao.KhachHang_DAO;
import entity.KhachHang;
import ui.gui.GUI_QuanLyCuaHang;

public class TopKhachHangDialog extends JDialog {
    private static final long serialVersionUID = 1L;

    public TopKhachHangDialog(GUI_QuanLyCuaHang parent) {
        super(parent, "Top 5 Khách Hàng", true);
        setSize(800, 600);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Main panel with BorderLayout
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10)); // Padding for main panel

        // Title label
        JLabel titleLabel = new JLabel("Top 5 Khách Hàng Thường Xuyên");
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(titleLabel, java.awt.BorderLayout.NORTH);

        // Content panel for table
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new java.awt.BorderLayout());
        contentPanel.setBorder(new TitledBorder("Danh Sách Khách Hàng")); // Titled border

        // Table setup
        String[] columnNames = {"Mã KH", "Tên KH", "SĐT", "Điểm Tích Lũy"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Dialog", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.setAutoCreateRowSorter(true); // Enable sorting
        table.setBorder(new EmptyBorder(5, 5, 5, 5));

        KhachHang_DAO khDAO = new KhachHang_DAO();
        try {
            List<KhachHang> dsKhachHang = khDAO.getTop5KH();
            if (dsKhachHang == null || dsKhachHang.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Không có khách hàng nào trong danh sách!", 
                    "Thông báo", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                int count = 0;
                for (KhachHang kh : dsKhachHang) {
                    if (count >= 5) break;
                    Object[] rowData = {
                        kh.getMaKH(),
                        kh.getTenKH(),
                        kh.getSDT(),
                        kh.getDiemTichLuy()
                    };
                    tableModel.addRow(rowData);
                    count++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi khi lấy danh sách khách hàng: " + e.getMessage(), 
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