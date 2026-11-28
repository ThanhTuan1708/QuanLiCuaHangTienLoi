package ui.forms;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import dao.KhachHang_DAO;
import entity.ChiTietHoaDon;
import entity.KhachHang;
import entity.SanPham;

/**
 * Hộp thoại chọn khách hàng trước khi thanh toán.
 *
 * Hộp thoại này CHỈ xác định khách hàng (khách mới / thành viên / khách lẻ).
 * Việc lưu hóa đơn do màn hình gọi đảm nhận, để mỗi lần thanh toán chỉ tạo đúng một hóa đơn.
 */
public class FormKhachHang extends JDialog implements ActionListener {
    private static final long serialVersionUID = 1L;
    private static final Font LABEL_FONT = new Font("Dialog", Font.BOLD, 20);
    private static final Font TEXT_FONT = new Font("Dialog", Font.PLAIN, 20);

    private final KhachHang_DAO khachHangDAO = new KhachHang_DAO();
    private final List<ChiTietHoaDon> cartItems;

    private JTextField txtMaKH;
    private JTextField txtHoTenKH;
    private JTextField txtSDT;
    private JButton btnThanhToan;
    private JButton btnKhachLe;
    private JButton btnKiemTraKhachHang;
    private JButton btnThanhToanCu;
    private JTextField txtMaKH_2;
    private JTextField txtHoTen_2;
    private JTextField txtSDT_2;
    private JTextField txtDiem_2;
    private KhachHang khachHangThanhVien;

    private KhachHang selectedKhachHang;
    private boolean daXacNhan = false;

    public FormKhachHang(String maNV, List<ChiTietHoaDon> cartItems) {
        this.cartItems = cartItems;
        setTitle("Thanh toán hóa đơn");
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(620, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.addTab("Khách hàng mới", taoTabKhachMoi());
        tabbedPane.addTab("Thành viên", taoTabThanhVien());
        getContentPane().add(tabbedPane);

        btnThanhToan.addActionListener(this);
        btnKhachLe.addActionListener(this);
        btnKiemTraKhachHang.addActionListener(this);
        btnThanhToanCu.addActionListener(this);
        txtSDT_2.addActionListener(e -> timThanhVien()); // Enter để tìm
    }

    private JPanel taoTabKhachMoi() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(taoBangGioHang());
        panel.add(Box.createVerticalStrut(20));

        txtMaKH = new JTextField();
        txtMaKH.setEditable(false);
        try {
            txtMaKH.setText(khachHangDAO.generateMaKH());
        } catch (Exception e) {
            e.printStackTrace();
        }
        txtHoTenKH = new JTextField();
        txtSDT = new JTextField();

        panel.add(taoDong("Mã khách hàng:", txtMaKH));
        panel.add(Box.createVerticalStrut(10));
        panel.add(taoDong("Họ tên khách hàng:", txtHoTenKH));
        panel.add(Box.createVerticalStrut(10));
        panel.add(taoDong("Số điện thoại:", txtSDT));
        panel.add(Box.createVerticalStrut(20));

        Box bNut = Box.createHorizontalBox();
        btnThanhToan = new JButton("Thanh toán");
        btnThanhToan.setFont(LABEL_FONT);
        btnKhachLe = new JButton("Khách lẻ (không tích điểm)");
        btnKhachLe.setFont(new Font("Dialog", Font.PLAIN, 16));
        bNut.add(btnThanhToan);
        bNut.add(Box.createHorizontalStrut(20));
        bNut.add(btnKhachLe);
        panel.add(bNut);
        return panel;
    }

    private JPanel taoTabThanhVien() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtSDT_2 = new JTextField();
        txtMaKH_2 = new JTextField();
        txtMaKH_2.setEditable(false);
        txtHoTen_2 = new JTextField();
        txtHoTen_2.setEditable(false);
        txtDiem_2 = new JTextField();
        txtDiem_2.setEditable(false);

        panel.add(taoDong("Số điện thoại:", txtSDT_2));
        panel.add(Box.createVerticalStrut(20));
        panel.add(taoDong("Mã khách hàng:", txtMaKH_2));
        panel.add(Box.createVerticalStrut(10));
        panel.add(taoDong("Họ tên khách hàng:", txtHoTen_2));
        panel.add(Box.createVerticalStrut(10));
        panel.add(taoDong("Điểm tích lũy:", txtDiem_2));
        panel.add(Box.createVerticalStrut(20));

        panel.add(taoBangGioHang());
        panel.add(Box.createVerticalStrut(20));

        Box bNut = Box.createHorizontalBox();
        btnKiemTraKhachHang = new JButton("Kiểm tra");
        btnKiemTraKhachHang.setFont(LABEL_FONT);
        btnThanhToanCu = new JButton("Thanh toán");
        btnThanhToanCu.setFont(LABEL_FONT);
        bNut.add(btnKiemTraKhachHang);
        bNut.add(Box.createHorizontalStrut(20));
        bNut.add(btnThanhToanCu);
        panel.add(bNut);
        return panel;
    }

    private static Box taoDong(String nhan, JTextField txt) {
        Box b = Box.createHorizontalBox();
        JLabel lbl = new JLabel(nhan);
        lbl.setFont(LABEL_FONT);
        lbl.setPreferredSize(new Dimension(210, 30));
        lbl.setMaximumSize(new Dimension(210, 30));
        txt.setFont(TEXT_FONT);
        txt.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        b.add(lbl);
        b.add(Box.createHorizontalStrut(10));
        b.add(txt);
        return b;
    }

    private JScrollPane taoBangGioHang() {
        String[] cartCols = { "Mã sản phẩm", "Tên sản phẩm", "Giá bán", "Số lượng", "Thành tiền" };
        DefaultTableModel modelCart = new DefaultTableModel(cartCols, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        double tong = 0;
        for (ChiTietHoaDon ct : cartItems) {
            SanPham sp = ct.getSanPham();
            modelCart.addRow(new Object[] { sp.getMaSP(), sp.getTenSP(), String.format("%,.0f", sp.getGiaBan()),
                    ct.getSoLuong(), String.format("%,.0f", ct.tinhTien()) });
            tong += ct.tinhTien();
        }
        JTable tblCart = new JTable(modelCart);
        tblCart.setFont(new Font("Dialog", Font.PLAIN, 16));
        tblCart.setRowHeight(25);
        JScrollPane sp = new JScrollPane(tblCart);
        sp.setBorder(BorderFactory.createTitledBorder(String.format("Giỏ hàng - Tổng: %,.0f VNĐ", tong)));
        sp.setPreferredSize(new Dimension(580, 200));
        return sp;
    }

    /** Khách hàng đã chọn; null nếu là khách lẻ hoặc đã hủy. Dùng cùng {@link #isDaXacNhan()}. */
    public KhachHang getSelectedKhachHang() {
        return selectedKhachHang;
    }

    /** true nếu người dùng đã xác nhận thanh toán (kể cả khách lẻ), false nếu đóng hộp thoại. */
    public boolean isDaXacNhan() {
        return daXacNhan;
    }

    private void xacNhan(KhachHang kh) {
        selectedKhachHang = kh;
        daXacNhan = true;
        dispose();
    }

    private void thanhToanKhachMoi() {
        String hoTen = txtHoTenKH.getText().trim();
        String sdt = txtSDT.getText().trim();
        if (hoTen.isEmpty() || sdt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ họ tên và số điện thoại!");
            return;
        }
        if (!hoTen.matches("^[\\p{L}\\s]+$")) {
            JOptionPane.showMessageDialog(this, "Họ tên chỉ được chứa chữ cái và khoảng trắng!");
            txtHoTenKH.requestFocus();
            return;
        }
        if (!sdt.matches("^0\\d{9}$")) {
            JOptionPane.showMessageDialog(this, "Số điện thoại phải bắt đầu bằng 0 và có đúng 10 chữ số!");
            txtSDT.requestFocus();
            return;
        }
        try {
            KhachHang daCo = khachHangDAO.getKhachHangBySDT(sdt);
            if (daCo != null) {
                JOptionPane.showMessageDialog(this, "Số điện thoại này đã là thành viên (" + daCo.getMaKH() + " - "
                        + daCo.getTenKH() + ").\nVui lòng dùng tab \"Thành viên\".");
                return;
            }
            String maKH = khachHangDAO.generateMaKH(); // sinh lại để tránh trùng
            KhachHang kh = new KhachHang(maKH, hoTen, sdt, 0);
            khachHangDAO.addKhachHang(kh);
            xacNhan(kh);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi thêm khách hàng: " + e.getMessage());
        }
    }

    private void timThanhVien() {
        String sdt = txtSDT_2.getText().trim();
        khachHangThanhVien = null;
        txtMaKH_2.setText("");
        txtHoTen_2.setText("");
        txtDiem_2.setText("");
        if (sdt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại!");
            return;
        }
        try {
            KhachHang kh = khachHangDAO.getKhachHangBySDT(sdt);
            if (kh == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng với số điện thoại này!");
                return;
            }
            khachHangThanhVien = kh;
            txtMaKH_2.setText(kh.getMaKH());
            txtHoTen_2.setText(kh.getTenKH());
            txtDiem_2.setText(String.valueOf(kh.getDiemTichLuy()));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object o = e.getSource();
        if (o == btnThanhToan) {
            thanhToanKhachMoi();
        } else if (o == btnKhachLe) {
            xacNhan(null);
        } else if (o == btnKiemTraKhachHang) {
            timThanhVien();
        } else if (o == btnThanhToanCu) {
            if (khachHangThanhVien == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng tìm khách hàng theo số điện thoại trước!");
                return;
            }
            xacNhan(khachHangThanhVien);
        }
    }
}
