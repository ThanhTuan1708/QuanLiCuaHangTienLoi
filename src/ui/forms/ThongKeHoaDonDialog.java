package ui.forms;

import java.awt.BorderLayout;
import java.awt.Font;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import dao.HoaDon_DAO;
import entity.HoaDon;
import entity.KhachHang;

/** Bảng thống kê tất cả hóa đơn và tổng doanh thu. */
public class ThongKeHoaDonDialog extends JDialog {
    private static final long serialVersionUID = 1L;

    public ThongKeHoaDonDialog(JFrame parent) {
        super(parent, "Thống kê hóa đơn", true);
        setSize(900, 550);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Thống kê hóa đơn", SwingConstants.CENTER);
        title.setFont(new Font("Dialog", Font.BOLD, 22));
        panel.add(title, BorderLayout.NORTH);

        String[] cols = { "Mã HĐ", "Ngày lập", "Nhân viên", "Khách hàng", "Số SP", "Tổng tiền (VNĐ)" };
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 4) return Integer.class;
                if (columnIndex == 5) return Double.class;
                return String.class;
            }
        };
        JTable table = new JTable(model);
        table.setFont(new Font("Dialog", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.setAutoCreateRowSorter(true);
        table.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            private static final long serialVersionUID = 1L;
            {
                setHorizontalAlignment(SwingConstants.RIGHT);
            }

            @Override
            protected void setValue(Object value) {
                setText(value instanceof Number ? String.format("%,.0f", ((Number) value).doubleValue()) : "");
            }
        });
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JLabel lblTong = new JLabel(" ", SwingConstants.RIGHT);
        lblTong.setFont(new Font("Dialog", Font.BOLD, 18));
        panel.add(lblTong, BorderLayout.SOUTH);

        try {
            List<HoaDon> ds = new HoaDon_DAO().getThongKeHoaDon();
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            double tongDoanhThu = 0;
            for (HoaDon hd : ds) {
                KhachHang kh = hd.getKhachHang();
                String nv = hd.getNhanVien().getTenNV() == null ? hd.getNhanVien().getMaNV()
                        : hd.getNhanVien().getMaNV() + " - " + hd.getNhanVien().getTenNV();
                int soSP = hd.getDanhSachChiTiet().stream().mapToInt(ct -> ct.getSoLuong()).sum();
                model.addRow(new Object[] { hd.getMaHD(), hd.getNgayLapHD().format(dtf), nv,
                        kh == null ? "Khách lẻ" : kh.getMaKH() + " - " + kh.getTenKH(), soSP, hd.getTongTien() });
                tongDoanhThu += hd.getTongTien();
            }
            lblTong.setText(String.format("Số hóa đơn: %d    |    Tổng doanh thu: %,.0f VNĐ", ds.size(), tongDoanhThu));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi thống kê hóa đơn: " + e.getMessage(), "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }

        add(panel);
    }
}
