package ui.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;

import dao.HoaDon_DAO;
import dao.NhanVien_DAO;
import dao.SanPham_DAO;
import entity.*;
import ui.forms.FormKhachHang;

import java.awt.Component;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import javax.swing.JDialog;


public class GUI_NhanVienCuaHang extends JFrame implements ActionListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String THU_MUC_HOA_DON = "hoadon";
	private final JPanel panelSanPham = new JPanel();
	private final JTextField txtMaSP = new JTextField();
	private final JTextField txtTenSP = new JTextField();
	private final JTextField txtGiaBan = new JTextField();
	private final JComboBox<String> cboLoaiSP = new JComboBox<String>();
	private final JLabel lblMaSP = new JLabel("Mã sản phẩm: ");
	private final JLabel lblTenSP = new JLabel("Tên sản phẩm: ");
	private final JLabel lblGiaBan = new JLabel("Giá bán: ");
	private final JLabel lblLoaiSP = new JLabel("Loại sản phẩm: ");
	private final JButton btnThem = new JButton("Thêm");
	private final JButton btnXoa = new JButton("Xóa");
	private final JButton btnLuu = new JButton("Cập nhật");
	private final JButton btnHuy = new JButton("Xóa Trắng");
	private final JButton btnTimKiem = new JButton("Tìm kiếm");
	private final JButton btnXacNhan = new JButton("Xác nhận");
	private final JButton btnShow = new JButton("Hiện");
	private boolean isPasswordShown = false;
	private String currentMaNV = "";
	private JTable tbl;
	private DefaultTableModel model;
	private final JTextField txtMaSPGioHang = new JTextField(10);
	private final JButton btnThemVaoGio = new JButton("Thêm vào giỏ");
	private final JButton btnXoaKhoiGio = new JButton("Xóa khỏi giỏ");
	private final JButton btnXoaTatCa = new JButton("Xóa tất cả");
	private final JButton btnThanhToan = new JButton("Thanh toán");
	private final JLabel lblTongTien = new JLabel("Tổng tiền: 0 VNĐ");
	private JTable tblGioHang;
	private DefaultTableModel modelGioHang;
	private JPanel menuPanelDangXuat;

	private final JTextField txtMaNV_2;
	private final JTextField txtSDT_2;
	private final JTextField txtMaNV_1;
	private final JPasswordField txtMatKhau;
	private final JPasswordField txtMatKhauConfirm;
	private final JTextField txtCCCD;
	private final JPasswordField txtMatKhau_2;
	private final JTextField txtNgaySinh_2;
	private final JTextField txtHoTen_2;
	private final JPasswordField txtMatKhauOld;

	public GUI_NhanVienCuaHang(String maNV) throws Exception {
		setTitle("Phần mềm quản lý cửa hàng tiện lợi - Nhân viên");
		setSize(1000, 700);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		setIconImage(new ImageIcon(GUI_NhanVienCuaHang.class.getResource("/images/store-icon.png")).getImage());

		this.currentMaNV = maNV;

		getContentPane().setLayout(null);

		// Left Panel
		JPanel leftPanel = new JPanel();
		leftPanel.setBorder(new LineBorder(new Color(0, 0, 0)));
		leftPanel.setBackground(new Color(204, 204, 255));
		leftPanel.setLocation(0, 0);
		leftPanel.setSize(271, 669);
		getContentPane().add(leftPanel, BorderLayout.WEST);
		leftPanel.setLayout(null);

		JPanel logoPanel = new JPanel();
		logoPanel.setBackground(new Color(0, 153, 255));
		logoPanel.setBounds(0, 0, 271, 92);
		leftPanel.add(logoPanel);
		logoPanel.setLayout(null);

		JLabel logoLabel = new JLabel("Quản lý cửa hàng");
		logoLabel.setIcon(new ImageIcon(new ImageIcon(GUI_NhanVienCuaHang.class.getResource("/images/store-icon.png"))
				.getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH)));
		logoLabel.setIconTextGap(10);
		logoLabel.setHorizontalAlignment(SwingConstants.LEFT);
		logoLabel.setFont(new Font("Dialog", Font.BOLD, 20));
		logoLabel.setForeground(Color.WHITE);
		logoLabel.setBounds(5, 5, 266, 87);
		logoPanel.add(logoLabel); 
		
		JPanel menuPanel = new JPanel();
		menuPanel.setBackground(new Color(0, 0, 0, 0));
		menuPanel.setBounds(0, 90, 271, 579);
		leftPanel.add(menuPanel);
		menuPanel.setLayout(null);

		JPanel menuPanelInfo = new JPanel();
		menuPanelInfo.setBackground(new Color(36, 31, 49));
		menuPanelInfo.setBounds(0, 30, 271, 80);
		menuPanel.add(menuPanelInfo);
		menuPanelInfo.setLayout(new BorderLayout(0, 0));

		JLabel lblThongTinPhanMem = new JLabel("Thông Tin Phần Mềm");
		lblThongTinPhanMem.setIcon(new ImageIcon(new ImageIcon(GUI_NhanVienCuaHang.class.getResource("/images/info.png"))
				.getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH)));
		lblThongTinPhanMem.setIconTextGap(10);
		lblThongTinPhanMem.setForeground(Color.WHITE);
		lblThongTinPhanMem.setHorizontalAlignment(SwingConstants.CENTER);
		lblThongTinPhanMem.setFont(new Font("Dialog", Font.BOLD, 20));
		menuPanelInfo.add(lblThongTinPhanMem, BorderLayout.CENTER);

		JPanel menuPanelSanPham = new JPanel();
		menuPanelSanPham.setBackground(new Color(36, 31, 49));
		menuPanelSanPham.setBounds(0, 130, 271, 80);
		menuPanel.add(menuPanelSanPham);
		menuPanelSanPham.setLayout(new BorderLayout(0, 0));

		JLabel lblQuanLySanPham = new JLabel("Quản Lý Sản Phẩm   ");
		lblQuanLySanPham.setIcon(new ImageIcon(new ImageIcon(GUI_NhanVienCuaHang.class.getResource("/images/qlsp.png"))
				.getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH)));
		lblQuanLySanPham.setIconTextGap(10);
		lblQuanLySanPham.setForeground(Color.WHITE);
		lblQuanLySanPham.setHorizontalAlignment(SwingConstants.CENTER);
		lblQuanLySanPham.setFont(new Font("Dialog", Font.BOLD, 20));
		menuPanelSanPham.add(lblQuanLySanPham, BorderLayout.CENTER);

		JPanel menuPanelThanhToan = new JPanel();
		menuPanelThanhToan.setBackground(new Color(36, 31, 49));
		menuPanelThanhToan.setBounds(0, 230, 271, 80);
		menuPanel.add(menuPanelThanhToan);
		menuPanelThanhToan.setLayout(new BorderLayout(0, 0));

		JLabel lblThanhToan = new JLabel("Tạo Hóa Đơn            ");
		lblThanhToan.setIcon(new ImageIcon(new ImageIcon(GUI_NhanVienCuaHang.class.getResource("/images/thanhtoan.png"))
				.getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH)));
		lblThanhToan.setIconTextGap(10);
		lblThanhToan.setForeground(Color.WHITE);
		lblThanhToan.setHorizontalAlignment(SwingConstants.CENTER);
		lblThanhToan.setFont(new Font("Dialog", Font.BOLD, 20));
		menuPanelThanhToan.add(lblThanhToan);

		JPanel menuPanelAdjustInfo = new JPanel();
		menuPanelAdjustInfo.setBackground(new Color(36, 31, 49));
		menuPanelAdjustInfo.setBounds(0, 330, 271, 80);
		menuPanel.add(menuPanelAdjustInfo);
		menuPanelAdjustInfo.setLayout(new BorderLayout(0, 0));

		JLabel lblChinhSuaThongTin = new JLabel("Thông Tin Nhân Viên");
		lblChinhSuaThongTin.setIcon(new ImageIcon(new ImageIcon(GUI_NhanVienCuaHang.class.getResource("/images/edit.png"))
				.getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH)));
		lblChinhSuaThongTin.setIconTextGap(10);
		lblChinhSuaThongTin.setForeground(Color.WHITE);
		lblChinhSuaThongTin.setHorizontalAlignment(SwingConstants.CENTER);
		lblChinhSuaThongTin.setFont(new Font("Dialog", Font.BOLD, 20));
		menuPanelAdjustInfo.add(lblChinhSuaThongTin);

		JLabel lblWelcome = new JLabel("Welcome, " + currentMaNV);
		lblWelcome.setHorizontalAlignment(SwingConstants.CENTER);
		lblWelcome.setBounds(0, 620, 271, 28);
		lblWelcome.setFont(new Font("Dialog", Font.BOLD, 20));
		leftPanel.add(lblWelcome);

		// Content Panel
		JPanel contentPanel = new JPanel();
		contentPanel.setBounds(271, 0, 725, 669);
		getContentPane().add(contentPanel);
		contentPanel.setLayout(null);

		// Tạo panel đăng xuất
		menuPanelDangXuat = new JPanel();
		menuPanelDangXuat.setBackground(new Color(36, 31, 49));
		menuPanelDangXuat.setBounds(0, 430, 271, 60); // Đặt ở dưới cùng của menu
		menuPanel.add(menuPanelDangXuat);
		menuPanelDangXuat.setLayout(new BorderLayout(0, 0));

		JLabel lblDangXuat = new JLabel("Đăng xuất");
		lblDangXuat.setForeground(Color.WHITE);
		lblDangXuat.setHorizontalAlignment(SwingConstants.CENTER);
		lblDangXuat.setFont(new Font("Dialog", Font.BOLD, 18));
		menuPanelDangXuat.add(lblDangXuat, BorderLayout.CENTER);

		// Thêm biểu tượng đăng xuất (tùy chọn)
		JLabel lblIconDangXuat = new JLabel(new ImageIcon("images/logout_icon.png")); // Thay đổi đường dẫn nếu cần
		lblIconDangXuat.setHorizontalAlignment(SwingConstants.RIGHT);
		lblDangXuat.setIconTextGap(10);
		menuPanelDangXuat.add(lblIconDangXuat, BorderLayout.WEST);

		// Create table
		createTable();
		
		

		// Panel Thông tin phần mềm
		JPanel panelInfo = new JPanel();
		panelInfo.setBounds(0, 0, 725, 669);
		panelInfo.setLayout(null);

		JPanel panelTitle = new JPanel();
		panelTitle.setBounds(0, 12, 725, 68);
		panelInfo.add(panelTitle);
		panelTitle.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		JLabel lblPhanMem = new JLabel("Phần mềm quản lý cửa hàng tiện lợi");
		lblPhanMem.setForeground(new Color(0, 153, 255));
		lblPhanMem.setFont(new Font("Dialog", Font.BOLD, 30));
		panelTitle.add(lblPhanMem);

		JPanel panelNhom = new JPanel();
		panelNhom.setBounds(0, 72, 725, 45);
		panelInfo.add(panelNhom);
		panelNhom.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		JLabel lblNhom = new JLabel("Nhóm 7:");
		lblNhom.setFont(new Font("Dialog", Font.BOLD, 25));
		panelNhom.add(lblNhom);

		String[] thanhVien = { "Nguyễn Thanh Tuấn", "Nguyễn Văn Quốc", "Trần Đức Nam", "Nguyễn Trần Trọng Huy" };
		int y = 135;
		for (String tv : thanhVien) {
			JPanel panelTV = new JPanel();
			panelTV.setBounds(0, y, 725, 45);
			panelInfo.add(panelTV);
			panelTV.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			JLabel lblTV = new JLabel(tv);
			lblTV.setFont(new Font("Dialog", Font.BOLD, 25));
			panelTV.add(lblTV);
			y += 70;
		}

		contentPanel.add(panelInfo);

		// Panel Quản lý sản phẩm
		panelSanPham.setBounds(0, 0, 725, 669);
		panelSanPham.setBackground(UIManager.getColor("Button.background"));
		contentPanel.add(panelSanPham);
		panelSanPham.setLayout(null);

		JPanel inputPanel = new JPanel();
		inputPanel.setBorder(
				new TitledBorder(null, "Thông tin sản phẩm", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		inputPanel.setBounds(0, 0, 715, 220);
		panelSanPham.add(inputPanel);
		inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.X_AXIS));

		// Replace the box layout code in the product information panel section with
		// this:
		Box b = Box.createVerticalBox();
		Box b1 = Box.createHorizontalBox();
		Box b2 = Box.createHorizontalBox();
		Box b3 = Box.createHorizontalBox();
		Box b4 = Box.createHorizontalBox();

		// Set consistent width for all labels
		int labelWidth = 150;
		lblMaSP.setPreferredSize(new Dimension(labelWidth, 30));
		lblTenSP.setPreferredSize(new Dimension(labelWidth, 30));
		lblGiaBan.setPreferredSize(new Dimension(labelWidth, 30));
		lblLoaiSP.setPreferredSize(new Dimension(labelWidth, 30));

		lblMaSP.setFont(new Font("Arial", Font.BOLD, 15));
		b1.add(lblMaSP);
		b1.add(Box.createHorizontalStrut(10));
		txtMaSP.setFont(new Font("Arial", Font.PLAIN, 15));
		txtMaSP.setPreferredSize(new Dimension(300, 30));
		b1.add(txtMaSP);

		lblTenSP.setFont(new Font("Arial", Font.BOLD, 15));
		b2.add(lblTenSP);
		b2.add(Box.createHorizontalStrut(10));
		txtTenSP.setFont(new Font("Arial", Font.PLAIN, 15));
		txtTenSP.setPreferredSize(new Dimension(300, 30));
		b2.add(txtTenSP);

		lblGiaBan.setFont(new Font("Arial", Font.BOLD, 15));
		b3.add(lblGiaBan);
		b3.add(Box.createHorizontalStrut(10));
		txtGiaBan.setFont(new Font("Arial", Font.PLAIN, 15));
		txtGiaBan.setPreferredSize(new Dimension(300, 30));
		b3.add(txtGiaBan);

		lblLoaiSP.setFont(new Font("Arial", Font.BOLD, 15));
		b4.add(lblLoaiSP);
		b4.add(Box.createHorizontalStrut(10));
		cboLoaiSP.addItem("Đồ uống");
		cboLoaiSP.addItem("Thực phẩm");
		cboLoaiSP.addItem("Hàng gia dụng");
		cboLoaiSP.setFont(new Font("Arial", Font.PLAIN, 15));
		cboLoaiSP.setPreferredSize(new Dimension(200, 30));
		b4.add(cboLoaiSP);
		
		JPanel pBtn = new JPanel();
		
		btnThem.setFont(new Font("Arial", Font.BOLD, 15));
		btnThem.setBackground(new Color(0, 102, 204)); // Green color for add
		btnThem.setForeground(Color.WHITE);
		btnThem.setPreferredSize(new Dimension(120, 30));
		btnThem.setToolTipText("Thêm sản phẩm mới");
		pBtn.add(btnThem);
		pBtn.add(Box.createHorizontalStrut(10));

		btnXoa.setFont(new Font("Arial", Font.BOLD, 15));
		btnXoa.setBackground(new Color(255, 51, 51));
		btnXoa.setForeground(Color.WHITE);
		btnXoa.setPreferredSize(new Dimension(120, 30));
		btnXoa.setToolTipText("Xóa sản phẩm đã chọn");
		pBtn.add(btnXoa);
		pBtn.add(Box.createHorizontalStrut(10));
		
		btnLuu.setFont(new Font("Arial", Font.BOLD, 15));
		btnLuu.setBackground(new Color(0, 204, 102));
		btnLuu.setForeground(Color.WHITE);
		btnLuu.setPreferredSize(new Dimension(120, 30));
		btnLuu.setToolTipText("Lưu chỉnh sửa sản phẩm");
		pBtn.add(btnLuu);
		pBtn.add(Box.createHorizontalStrut(10));

		btnHuy.setFont(new Font("Arial", Font.BOLD, 15));
		btnHuy.setBackground(new Color(255, 153, 0));
		btnHuy.setForeground(Color.WHITE);
		btnHuy.setPreferredSize(new Dimension(120, 30));
		btnHuy.setToolTipText("Xóa trắng các trường nhập");
		pBtn.add(btnHuy);

		btnTimKiem.setFont(new Font("Arial", Font.BOLD, 15));
		btnTimKiem.setBackground(new Color(153, 153, 153));
		btnTimKiem.setForeground(Color.WHITE);
		btnTimKiem.setPreferredSize(new Dimension(120, 30));
		btnTimKiem.setToolTipText("Tìm kiếm sản phẩm theo mã");
		pBtn.add(btnTimKiem);

		b.add(Box.createVerticalStrut(10));
		b.add(b1);
		b.add(Box.createVerticalStrut(10));
		b.add(b2);
		b.add(Box.createVerticalStrut(10));
		b.add(b3);
		b.add(Box.createVerticalStrut(10));
		b.add(b4);
		b.add(Box.createVerticalStrut(10));
		b.add(pBtn);
		b.add(Box.createVerticalStrut(10));

		inputPanel.add(b);

		// Điều chỉnh vị trí của bảng danh sách sản phẩm
		JScrollPane tblPane = new JScrollPane(tbl);
		tblPane.setBorder(BorderFactory.createTitledBorder("Danh sách sản phẩm"));
		tblPane.setBounds(0, 230, 715, 439); // Dịch lên từ y=285 xuống y=230, tăng chiều cao
		panelSanPham.add(tblPane);

		// Panel Tạo Giỏ Hàng
		JPanel panelGioHang = new JPanel();
		panelGioHang.setBounds(0, 0, 725, 669);
		panelGioHang.setBackground(UIManager.getColor("Button.background"));
		contentPanel.add(panelGioHang);
		panelGioHang.setLayout(null);

		// Input panel for searching and adding products
		JPanel inputGioHangPanel = new JPanel();
		inputGioHangPanel.setBorder(
				new TitledBorder(null, "Thêm sản phẩm vào giỏ", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		inputGioHangPanel.setBounds(0, 0, 715, 100);
		panelGioHang.add(inputGioHangPanel);
		inputGioHangPanel.setLayout(new BoxLayout(inputGioHangPanel, BoxLayout.Y_AXIS));

		Box bGioHang = Box.createHorizontalBox();
		JLabel lblMaSPGioHang = new JLabel("Mã sản phẩm: ");
		lblMaSPGioHang.setFont(new Font("Arial", Font.PLAIN, 15));
		bGioHang.add(lblMaSPGioHang);
		txtMaSPGioHang.setFont(new Font("Arial", Font.PLAIN, 15));
		bGioHang.add(txtMaSPGioHang);
		bGioHang.add(Box.createHorizontalStrut(10));
		btnThemVaoGio.setFont(new Font("Arial", Font.BOLD, 15));
		bGioHang.add(btnThemVaoGio);
		inputGioHangPanel.add(Box.createVerticalStrut(10));
		inputGioHangPanel.add(bGioHang);
		inputGioHangPanel.add(Box.createVerticalStrut(10));

		// Cart table
		String[] tblGioHangCols = { "Mã sản phẩm", "Tên sản phẩm", "Giá bán", "Số lượng", "Thành tiền" };
		modelGioHang = new DefaultTableModel(tblGioHangCols, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return column == 3; // Allow editing only for quantity column
			}
		};
		tblGioHang = new JTable(modelGioHang);
		tblGioHang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tblGioHang.getColumnModel().getColumn(0).setPreferredWidth(50);
		tblGioHang.getColumnModel().getColumn(1).setPreferredWidth(150);
		tblGioHang.getColumnModel().getColumn(2).setPreferredWidth(80);
		tblGioHang.getColumnModel().getColumn(3).setPreferredWidth(50);
		tblGioHang.getColumnModel().getColumn(4).setPreferredWidth(80);
		tblGioHang.setRowHeight(30);
		tblGioHang.setFont(new Font("Arial", Font.PLAIN, 20));

		JScrollPane tblGioHangPane = new JScrollPane(tblGioHang);
		tblGioHangPane.setBorder(BorderFactory.createTitledBorder("Giỏ hàng"));
		tblGioHangPane.setBounds(0, 100, 715, 484);
		panelGioHang.add(tblGioHangPane);

		// Buttons and total amount
		JPanel buttonGioHangPanel = new JPanel();
		buttonGioHangPanel.setBounds(0, 585, 715, 84);
		panelGioHang.add(buttonGioHangPanel);
		buttonGioHangPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

		btnXoaKhoiGio.setFont(new Font("Arial", Font.BOLD, 15));
		btnXoaTatCa.setFont(new Font("Arial", Font.BOLD, 15));
		btnThanhToan.setFont(new Font("Arial", Font.BOLD, 15));
		lblTongTien.setFont(new Font("Arial", Font.BOLD, 20));
		buttonGioHangPanel.add(btnXoaKhoiGio);
		buttonGioHangPanel.add(btnXoaTatCa);
		buttonGioHangPanel.add(btnThanhToan);
		buttonGioHangPanel.add(Box.createHorizontalStrut(20));
		buttonGioHangPanel.add(lblTongTien);

		// Initially hide panelGioHang
		panelGioHang.setVisible(false);

		// Add action listeners for cart buttons
		btnThemVaoGio.addActionListener(this);
		txtMaSPGioHang.addActionListener(this); // Enter (hoặc máy quét mã vạch) để thêm vào giỏ
		btnXoaKhoiGio.addActionListener(this);
		btnXoaTatCa.addActionListener(this);
		btnThanhToan.addActionListener(this);

		// Table cell editor for quantity
		tblGioHang.getModel().addTableModelListener(e -> {
			if (e.getType() == TableModelEvent.UPDATE) {
				int row = e.getFirstRow();
				int column = e.getColumn();
				if (column == 3) { // Quantity column
					try {
						int newQuantity = Integer.parseInt(tblGioHang.getValueAt(row, 3).toString());
						if (newQuantity < 1) {
							JOptionPane.showMessageDialog(null, "Số lượng phải lớn hơn 0");
							tblGioHang.setValueAt(1, row, 3);
							newQuantity = 1;
						}
						double price = Double.parseDouble(tblGioHang.getValueAt(row, 2).toString());
						tblGioHang.setValueAt(price * newQuantity, row, 4);
						updateTotalAmount();
					} catch (NumberFormatException ex) {
						JOptionPane.showMessageDialog(null, "Số lượng phải là số nguyên");
						tblGioHang.setValueAt(1, row, 3);
						updateTotalAmount();
					}
				}
			}
		});

		// Panel Chỉnh sửa thông tin
		JPanel panelAdjustInfo = new JPanel();
		panelAdjustInfo.setBounds(0, 0, 725, 669);
		contentPanel.add(panelAdjustInfo);
		panelAdjustInfo.setLayout(new BoxLayout(panelAdjustInfo, BoxLayout.Y_AXIS));

		Box b10_1 = Box.createVerticalBox();
		b10_1.setBorder(BorderFactory.createTitledBorder("Đổi mật khẩu"));
		panelAdjustInfo.add(b10_1);

		JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JLabel lblMaNV_1 = new JLabel("Mã nhân viên: ");
		lblMaNV_1.setFont(new Font("Arial", Font.BOLD, 20));
		p1.add(lblMaNV_1);
		txtMaNV_1 = new JTextField(25);
		txtMaNV_1.setText(currentMaNV);
		txtMaNV_1.setEditable(false);
		txtMaNV_1.setFont(new Font("Arial", Font.PLAIN, 20));
		p1.add(txtMaNV_1);
		b10_1.add(p1);
		b10_1.add(Box.createVerticalStrut(20));

		JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JLabel lblMatKhauCu = new JLabel("Mật khẩu cũ: ");
		lblMatKhauCu.setFont(new Font("Arial", Font.BOLD, 20));
		p2.add(lblMatKhauCu);
		txtMatKhauOld = new JPasswordField(20);
		txtMatKhauOld.setFont(new Font("Arial", Font.PLAIN, 20));
		p2.add(txtMatKhauOld);
		btnShow.setPreferredSize(new Dimension(80, 30));
		p2.add(btnShow);
		b10_1.add(p2);
		b10_1.add(Box.createVerticalStrut(20));

		JPanel p3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JLabel lblMatKhauMoi = new JLabel("Mật khẩu mới: ");
		lblMatKhauMoi.setFont(new Font("Dialog", Font.BOLD, 20));
		p3.add(lblMatKhauMoi);
		txtMatKhau = new JPasswordField(25);
		txtMatKhau.setFont(new Font("Dialog", Font.PLAIN, 20));
		p3.add(txtMatKhau);
		b10_1.add(p3);
		b10_1.add(Box.createVerticalStrut(20));

		JPanel p4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JLabel lblXacNhanMatKhau = new JLabel("Xác nhận mật khẩu: ");
		lblXacNhanMatKhau.setFont(new Font("Dialog", Font.BOLD, 20));
		p4.add(lblXacNhanMatKhau);
		txtMatKhauConfirm = new JPasswordField(25);
		txtMatKhauConfirm.setFont(new Font("Dialog", Font.PLAIN, 20));
		p4.add(txtMatKhauConfirm);
		b10_1.add(p4);
		b10_1.add(Box.createVerticalStrut(15));

		JPanel p5 = new JPanel();
		btnXacNhan.setFont(new Font("Arial", Font.BOLD, 16));
		p5.add(btnXacNhan);
		b10_1.add(p5);

		Dimension labelSize = new Dimension(200, 30);
		lblMaNV_1.setPreferredSize(labelSize);
		lblMatKhauCu.setPreferredSize(labelSize);
		lblMatKhauMoi.setPreferredSize(labelSize);
		lblXacNhanMatKhau.setPreferredSize(labelSize);

		Box b10_2 = Box.createVerticalBox();
		panelAdjustInfo.add(b10_2);
		b10_2.setBorder(BorderFactory.createTitledBorder("Thông tin nhân viên"));
		b10_2.add(Box.createVerticalStrut(15));

		Dimension labelSize2 = new Dimension(200, 30);

		Box b11_2 = Box.createHorizontalBox();
		JLabel lblMaNV = new JLabel("Mã nhân viên: ");
		lblMaNV.setFont(new Font("Arial", Font.BOLD, 20));
		lblMaNV.setPreferredSize(labelSize2);
		b11_2.add(lblMaNV);
		txtMaNV_2 = new JTextField(20);
		txtMaNV_2.setEditable(false);
		txtMaNV_2.setFont(new Font("Arial", Font.PLAIN, 20));
		b11_2.add(txtMaNV_2);
		b10_2.add(b11_2);

		Box b12_2 = Box.createHorizontalBox();
		JLabel lblMatKhau = new JLabel("Mật khẩu: ");
		lblMatKhau.setFont(new Font("Arial", Font.BOLD, 20));
		lblMatKhau.setPreferredSize(labelSize2);
		b12_2.add(lblMatKhau);
		txtMatKhau_2 = new JPasswordField(20);
		txtMatKhau_2.setEditable(false);
		txtMatKhau_2.setFont(new Font("Arial", Font.PLAIN, 20));
		b12_2.add(txtMatKhau_2);
		b10_2.add(b12_2);

		Box b13_2 = Box.createHorizontalBox();
		JLabel lblHoTen = new JLabel("Họ tên: ");
		lblHoTen.setFont(new Font("Dialog", Font.BOLD, 20));
		lblHoTen.setPreferredSize(labelSize2);
		b13_2.add(lblHoTen);
		txtHoTen_2 = new JTextField(20);
		txtHoTen_2.setEditable(false);
		txtHoTen_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		b13_2.add(txtHoTen_2);
		b10_2.add(b13_2);

		Box b14_2 = Box.createHorizontalBox();
		JLabel lblNgaySinh = new JLabel("Ngày sinh: ");
		lblNgaySinh.setFont(new Font("Dialog", Font.BOLD, 20));
		lblNgaySinh.setPreferredSize(labelSize2);
		b14_2.add(lblNgaySinh);
		txtNgaySinh_2 = new JTextField(20);
		txtNgaySinh_2.setEditable(false);
		txtNgaySinh_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		b14_2.add(txtNgaySinh_2);
		b10_2.add(b14_2);

		Box b15_2 = Box.createHorizontalBox();
		JLabel lblSDT = new JLabel("Số điện thoại: ");
		lblSDT.setFont(new Font("Dialog", Font.BOLD, 20));
		lblSDT.setPreferredSize(labelSize2);
		b15_2.add(lblSDT);
		txtSDT_2 = new JTextField(20);
		txtSDT_2.setEditable(false);
		txtSDT_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		b15_2.add(txtSDT_2);
		b10_2.add(b15_2);

		Box b16_2 = Box.createHorizontalBox();
		JLabel lblCCCD = new JLabel("CCCD: ");
		lblCCCD.setFont(new Font("Dialog", Font.BOLD, 20));
		lblCCCD.setPreferredSize(labelSize2);
		b16_2.add(lblCCCD);
		txtCCCD = new JTextField(20);
		txtCCCD.setEditable(false);
		txtCCCD.setFont(new Font("Dialog", Font.PLAIN, 20));
		b16_2.add(txtCCCD);
		b10_2.add(b16_2);

		// Ban đầu chỉ hiển thị panel thông tin
		panelSanPham.setVisible(false);
		panelAdjustInfo.setVisible(false);
		panelGioHang.setVisible(false);

		menuPanelDangXuat.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int confirm = JOptionPane.showConfirmDialog(GUI_NhanVienCuaHang.this,
						"Bạn có chắc chắn muốn đăng xuất không?", "Xác nhận đăng xuất", JOptionPane.YES_NO_OPTION);

				if (confirm == JOptionPane.YES_OPTION) {
					dispose();
					ui.Application.showLogin();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				menuPanelDangXuat.setBackground(new Color(232, 17, 35)); // M
				setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				menuPanelDangXuat.setBackground(new Color(36, 31, 49));
				setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});

		// Menu handlers
		menuPanelInfo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				panelInfo.setVisible(true);
				panelSanPham.setVisible(false);
				panelAdjustInfo.setVisible(false);
				panelGioHang.setVisible(false);
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				menuPanelInfo.setBackground(new Color(0, 204, 255));
				setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				menuPanelInfo.setBackground(new Color(36, 31, 49));
				setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});

		menuPanelSanPham.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				panelInfo.setVisible(false);
				panelSanPham.setVisible(true);
				panelAdjustInfo.setVisible(false);
				panelGioHang.setVisible(false);
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				menuPanelSanPham.setBackground(new Color(0, 204, 255));
				setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				menuPanelSanPham.setBackground(new Color(36, 31, 49));
				setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});

		menuPanelThanhToan.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				panelGioHang.setVisible(true);
				panelInfo.setVisible(false);
				panelSanPham.setVisible(false);
				panelAdjustInfo.setVisible(false);
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				menuPanelThanhToan.setBackground(new Color(0, 204, 255));
				setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				menuPanelThanhToan.setBackground(new Color(36, 31, 49));
				setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});

		menuPanelAdjustInfo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				panelInfo.setVisible(false);
				panelSanPham.setVisible(false);
				panelAdjustInfo.setVisible(true);
				panelGioHang.setVisible(false);
				try {
					loadDataToPanelAdjustInfo();
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				menuPanelAdjustInfo.setBackground(new Color(0, 204, 255));
				setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				menuPanelAdjustInfo.setBackground(new Color(36, 31, 49));
				setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});

		// Action listeners
		btnThem.addActionListener(this);
		btnXoa.addActionListener(this);
		btnLuu.addActionListener(this);
		btnHuy.addActionListener(this);
		btnTimKiem.addActionListener(this);
		btnXacNhan.addActionListener(this);
		btnShow.addActionListener(this);

		tbl.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int row = tbl.getSelectedRow();
				if (row == -1) {
					return;
				}
				txtMaSP.setText(tbl.getValueAt(row, 0).toString());
				txtMaSP.setEditable(false); // không cho sửa mã khi cập nhật
				txtTenSP.setText(tbl.getValueAt(row, 1).toString());
				txtGiaBan.setText(String.format("%.0f", (Double) tbl.getValueAt(row, 2)));
				cboLoaiSP.setSelectedItem(tbl.getValueAt(row, 3).toString());
			}
		});

		loadDataToPanelAdjustInfo();
	}

	private void createTable() {
		String[] tblCols = { "Mã sản phẩm", "Tên sản phẩm", "Giá bán", "Loại sản phẩm" };
		model = new DefaultTableModel(tblCols, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tbl = new JTable(model);
		tbl.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tbl.getColumnModel().getColumn(0).setPreferredWidth(50);
		tbl.getColumnModel().getColumn(1).setPreferredWidth(150);
		tbl.getColumnModel().getColumn(2).setPreferredWidth(80);
		tbl.getColumnModel().getColumn(3).setPreferredWidth(100);
		tbl.setRowHeight(30);
		tbl.setFont(new Font("Arial", Font.PLAIN, 20));

		refreshTable();
	}
	
	

	private void refreshTable() {
		model.setRowCount(0);
		SanPham_DAO spDAO = new SanPham_DAO();
		List<SanPham> list;
		try {
			list = spDAO.getAllSanPham();
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Không tải được danh sách sản phẩm: " + e.getMessage());
			return;
		}
		for (SanPham sp : list) {
			model.addRow(new Object[] { sp.getMaSP(), sp.getTenSP(), sp.getGiaBan(), sp.getLoaiSP() });
		}
	}

	private void loadDataToPanelAdjustInfo() throws Exception {
		NhanVien_DAO nvDAO = new NhanVien_DAO();
		NhanVien nv = nvDAO.getNhanVienByID(currentMaNV);
		if (nv != null) {
			txtMaNV_2.setText(nv.getMaNV());
			txtMatKhau_2.setText(nv.getMatKhau());
			txtHoTen_2.setText(nv.getTenNV());
			txtNgaySinh_2.setText(nv.getNgaySinh().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
			txtSDT_2.setText(nv.getSDT());
			txtCCCD.setText(nv.getCccd());
		}
	}

	private void clearInputs() {
		tbl.clearSelection();
		txtMaSP.setEditable(true);
		txtMaSP.setText("");
		txtTenSP.setText("");
		txtGiaBan.setText("");
		cboLoaiSP.setSelectedIndex(0);
	}
	
	private void showInvoiceDialog(HoaDon hoaDon) {
	    JDialog dialogHoaDon = new JDialog();
	    dialogHoaDon.setTitle("Hóa Đơn");
	    dialogHoaDon.setSize(500, 600);
	    dialogHoaDon.setLocationRelativeTo(null);
	    dialogHoaDon.setModal(true);

	    JPanel panelHoaDon = new JPanel();
	    panelHoaDon.setLayout(new BoxLayout(panelHoaDon, BoxLayout.Y_AXIS));

	    // Thông tin hóa đơn
	    JLabel lblTitle = new JLabel("HÓA ĐƠN BÁN HÀNG");
	    lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
	    lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

	    JLabel lblMaHD = new JLabel("Mã hóa đơn: " + hoaDon.getMaHD());
	    JLabel lblNgay = new JLabel("Ngày lập: " + hoaDon.getNgayLapHD().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
	    JLabel lblNV = new JLabel("Nhân viên: " + hoaDon.getNhanVien().getMaNV());
	    JLabel lblKH = new JLabel("Khách hàng: " + moTaKhachHang(hoaDon));
	    JLabel lblDiem = new JLabel(hoaDon.getKhachHang() == null ? " "
	            : "Điểm cộng: +" + hoaDon.tinhDiemTichLuy() + " (tổng: " + hoaDon.getKhachHang().getDiemTichLuy() + ")");

	    // Thêm chi tiết hóa đơn
	    String[] columnNames = {"Mã SP", "Tên SP", "Đơn giá", "SL", "Thành tiền"};
	    DefaultTableModel modelHD = new DefaultTableModel(columnNames, 0);
	    JTable tblHoaDon = new JTable(modelHD);

	    double tempTongTien = 0;
	    for (ChiTietHoaDon ct : hoaDon.getDanhSachChiTiet()) {
	        SanPham sp = ct.getSanPham();
	        double thanhTien = sp.getGiaBan() * ct.getSoLuong();
	        modelHD.addRow(new Object[] {
	            sp.getMaSP(),
	            sp.getTenSP(),
	            String.format("%,.0f", sp.getGiaBan()),
	            ct.getSoLuong(),
	            String.format("%,.0f", thanhTien)
	        });
	        tempTongTien += thanhTien;
	    }
	    final double tongTien = tempTongTien;

	    JLabel lblTongTien = new JLabel("Tổng tiền: " + String.format("%,.0f VNĐ", tongTien));
	    lblTongTien.setFont(new Font("Arial", Font.BOLD, 16));

	    JButton btnOK = new JButton("OK - Xuất hóa đơn");
	    btnOK.setAlignmentX(Component.CENTER_ALIGNMENT);
	    btnOK.addActionListener(e -> {
	        exportInvoiceToFile(hoaDon, tongTien);
	        dialogHoaDon.dispose();
	    });

	    JButton btnCancel = new JButton("Đóng");
	    btnCancel.setAlignmentX(Component.CENTER_ALIGNMENT);
	    btnCancel.addActionListener(e -> dialogHoaDon.dispose());

	    panelHoaDon.add(Box.createVerticalStrut(20));
	    panelHoaDon.add(lblTitle);
	    panelHoaDon.add(Box.createVerticalStrut(20));
	    panelHoaDon.add(lblMaHD);
	    panelHoaDon.add(lblNgay);
	    panelHoaDon.add(lblNV);
	    panelHoaDon.add(lblKH);
	    panelHoaDon.add(lblDiem);
	    panelHoaDon.add(Box.createVerticalStrut(20));
	    panelHoaDon.add(new JScrollPane(tblHoaDon));
	    panelHoaDon.add(Box.createVerticalStrut(20));
	    panelHoaDon.add(lblTongTien);
	    panelHoaDon.add(Box.createVerticalStrut(20));
	    panelHoaDon.add(btnOK);
	    panelHoaDon.add(Box.createVerticalStrut(10));
	    panelHoaDon.add(btnCancel);
	    panelHoaDon.add(Box.createVerticalStrut(20));

	    dialogHoaDon.add(panelHoaDon);
	    dialogHoaDon.setVisible(true);
	}

	private void exportInvoiceToFile(HoaDon hoaDon, double tongTien) {
	    try {
	    	// Kiểm tra mã hóa đơn
	        if (hoaDon.getMaHD() == null || hoaDon.getMaHD().trim().isEmpty()) {
	            throw new IllegalArgumentException("Mã hóa đơn không hợp lệ!");
	        }

	        // Kiểm tra các ký tự không hợp lệ trong mã hóa đơn
	        String invalidChars = "[\\\\/:*?\"<>|]";
	        if (hoaDon.getMaHD().matches(".*" + invalidChars + ".*")) {
	            throw new IllegalArgumentException("Mã hóa đơn chứa ký tự không hợp lệ cho tên file!");
	        }
	        // Lưu vào thư mục "hoadon" trong thư mục chạy chương trình (thư mục project)
	        File folder = new File(THU_MUC_HOA_DON);
	        if (!folder.exists() && !folder.mkdirs()) {
	            throw new IOException("Không thể tạo thư mục: " + folder.getAbsolutePath());
	        }
	        File file = new File(folder, "HoaDon" + hoaDon.getMaHD() + ".txt");
	        
	        // Ghi file với mã hóa UTF-8
	        try (FileWriter writer = new FileWriter(file, StandardCharsets.UTF_8);
	             PrintWriter print = new PrintWriter(writer)) {

	            // Ghi thông tin hóa đơn
	            print.println("================================");
	            print.println("        HÓA ĐƠN BÁN HÀNG      ");
	            print.println("================================");
	            print.println("Mã hóa đơn: " + hoaDon.getMaHD());
	            print.println("Ngày lập: " + hoaDon.getNgayLapHD().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
	            print.println("Nhân viên: " + hoaDon.getNhanVien().getMaNV());
	            print.println("Khách hàng: " + moTaKhachHang(hoaDon));
	            print.println("--------------------------------");
	            print.println("CHI TIẾT HÓA ĐƠN:");
	            print.println("------------------------------------------------------------");
	            print.printf("%-10s %-25s %-15s %-5s %-15s\n", "Mã SP", "Tên SP", "Đơn giá", "SL", "Thành tiền");

	            // Ghi chi tiết từng sản phẩm
	            for (ChiTietHoaDon ct : hoaDon.getDanhSachChiTiet()) {
	                SanPham sp = ct.getSanPham();
	                double thanhTien = sp.getGiaBan() * ct.getSoLuong();
	                print.printf("%-10s %-25s %-15s %-5d %-15s\n",
	                    sp.getMaSP(),
	                    sp.getTenSP(),
	                    String.format("%,.0f", sp.getGiaBan()),
	                    ct.getSoLuong(),
	                    String.format("%,.0f", thanhTien)
	                );
	            }

	            print.println("--------------------------------");
	            print.println("Tổng tiền: " + String.format("%,.0f VNĐ", tongTien));
	            print.println("================================");
	            print.println("        CẢM ƠN QUÝ KHÁCH      ");
	            print.println("================================");
	        }

	        JOptionPane.showMessageDialog(null, "Đã xuất hóa đơn thành công vào file: " + file.getAbsolutePath());

	    } catch (IOException e) {
	        e.printStackTrace(); // In chi tiết lỗi ra console để debug
	        JOptionPane.showMessageDialog(null, "Lỗi khi xuất hóa đơn: " + e.getMessage());
	    }
	}
	@SuppressWarnings("deprecation")
	@Override
	public void actionPerformed(ActionEvent e) {
	    Object o = e.getSource();

	    if (o.equals(btnThem)) {
	        try {
	            SanPham_DAO spDAO = new SanPham_DAO();
	            String maSP = txtMaSP.getText().trim();
	            if (spDAO.getSanPhamByID(maSP) != null) {
	                throw new Exception("Mã sản phẩm đã tồn tại");
	            }
	            if (!txtGiaBan.getText().matches("\\d+(\\.\\d+)?")) {
	                throw new Exception("Giá bán phải là số");
	            }
	            SanPham sp = new SanPham(maSP, txtTenSP.getText().trim(), Double.parseDouble(txtGiaBan.getText()),
	                    cboLoaiSP.getSelectedItem().toString());
	            spDAO.addSanPham(sp);
	            clearInputs();
	            JOptionPane.showMessageDialog(null, "Thêm thành công");
	            refreshTable();
	        } catch (Exception e2) {
	            JOptionPane.showMessageDialog(null, "Lỗi: " + e2.getMessage());
	        }
	    } else if (o.equals(btnXoa)) {
	        int row = tbl.getSelectedRow();
	        if (row == -1) {
	            JOptionPane.showMessageDialog(this, "Phải chọn một dòng để xóa");
	        } else if (JOptionPane.showConfirmDialog(this,
	                "Bạn có chắc chắn xóa sản phẩm " + tbl.getValueAt(row, 0) + " không?", "Cảnh báo",
	                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
	            String maSP = tbl.getValueAt(row, 0).toString();
	            SanPham_DAO spDAO = new SanPham_DAO();

	            try {
	                // Không xóa chi tiết hóa đơn cũ: làm vậy sẽ làm sai lịch sử bán hàng và doanh thu
	                if (spDAO.isSanPhamDaBan(maSP)) {
	                    JOptionPane.showMessageDialog(this, "Sản phẩm " + maSP
	                            + " đã có trong hóa đơn nên không thể xóa (để giữ đúng lịch sử doanh thu).");
	                    return;
	                }
	                spDAO.deleteSanPham(maSP);

	                clearInputs();
	                refreshTable();
	                JOptionPane.showMessageDialog(this, "Xóa sản phẩm thành công!");
	            } catch (Exception e1) {
	                e1.printStackTrace();
	                JOptionPane.showMessageDialog(this, "Lỗi xóa sản phẩm: " + e1.getMessage());
	            }
	        }
	    } else if (o.equals(btnLuu)) {
	        int row = tbl.getSelectedRow();
	        if (row != -1) {
	            try {
	                if (!txtGiaBan.getText().matches("\\d+(\\.\\d+)?")) {
	                    throw new Exception("Giá bán phải là số");
	                }
	                SanPham_DAO spDAO = new SanPham_DAO();
	                // Mã sản phẩm là khóa chính (đang được hóa đơn tham chiếu) nên giữ nguyên mã của dòng đã chọn
	                SanPham sp = new SanPham(tbl.getValueAt(row, 0).toString(), txtTenSP.getText().trim(),
	                        Double.parseDouble(txtGiaBan.getText()), cboLoaiSP.getSelectedItem().toString());
	                spDAO.updateSanPham(sp);
	                clearInputs();
	                JOptionPane.showMessageDialog(null, "Cập nhật thành công");
	                refreshTable();
	            } catch (Exception e2) {
	                JOptionPane.showMessageDialog(null, "Lỗi: " + e2.getMessage());
	            }
	        } else {
	            JOptionPane.showMessageDialog(null, "Chọn một sản phẩm để cập nhật");
	        }
	    } else if (o.equals(btnHuy)) {
	        clearInputs();
	    } else if (o.equals(btnTimKiem)) {
	        String input = JOptionPane.showInputDialog(null, "Nhập mã sản phẩm cần tìm: ");
	        if (input != null && !input.trim().isEmpty()) {
	            SanPham_DAO spDAO = new SanPham_DAO();
	            SanPham sp = null;
	            try {
	                sp = spDAO.getSanPhamByID(input);
	            } catch (Exception e1) {
	                e1.printStackTrace();
	            }
	            if (sp != null) {
	                for (int i = 0; i < tbl.getRowCount(); i++) {
	                    if (tbl.getValueAt(i, 0).toString().equalsIgnoreCase(input)) {
	                        tbl.setRowSelectionInterval(i, i);
	                        break;
	                    }
	                }
	            } else {
	                JOptionPane.showMessageDialog(null, "Không tìm thấy sản phẩm");
	            }
	        } else {
	            JOptionPane.showMessageDialog(null, "Mã sản phẩm không được để trống");
	        }
	    } else if (o.equals(btnShow)) {
	        isPasswordShown = !isPasswordShown;
	        if (isPasswordShown) {
	            txtMatKhauOld.setEchoChar((char) 0);
	        } else {
	            txtMatKhauOld.setEchoChar('*');
	        }
	    } else if (o.equals(btnXacNhan)) {
	        doiMatKhau();
	    } else if (o.equals(btnThemVaoGio) || o.equals(txtMaSPGioHang)) {
	        String maSP = txtMaSPGioHang.getText().trim();
	        if (maSP.isEmpty()) {
	            JOptionPane.showMessageDialog(null, "Vui lòng nhập mã sản phẩm!");
	        } else {
	            addProductToCart(maSP);
	        }
	    } else if (o.equals(btnXoaKhoiGio)) {
	        int row = tblGioHang.getSelectedRow();
	        if (row == -1) {
	            JOptionPane.showMessageDialog(null, "Vui lòng chọn sản phẩm để xóa!");
	        } else {
	            modelGioHang.removeRow(row);
	            updateTotalAmount();
	        }
	    } else if (o.equals(btnXoaTatCa)) {
	        if (modelGioHang.getRowCount() == 0) {
	            JOptionPane.showMessageDialog(null, "Giỏ hàng đã trống!");
	        } else if (JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa toàn bộ giỏ hàng?", "Xác nhận",
	                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
	            clearCart();
	        }
	    } else if (o.equals(btnThanhToan)) {
	        if (modelGioHang.getRowCount() == 0) {
	            JOptionPane.showMessageDialog(null, "Giỏ hàng trống, không thể thanh toán!");
	        } else {
	            try {
	                // Tạo danh sách chi tiết hóa đơn từ giỏ hàng
	                List<ChiTietHoaDon> cartItems = new ArrayList<>();
	                for (int i = 0; i < modelGioHang.getRowCount(); i++) {
	                    String maSP = modelGioHang.getValueAt(i, 0).toString();
	                    int soLuong = Integer.parseInt(modelGioHang.getValueAt(i, 3).toString());
	                    SanPham sp = new SanPham_DAO().getSanPhamByID(maSP);
	                    cartItems.add(new ChiTietHoaDon(sp, soLuong));
	                }

	                // Mở form chọn khách hàng (form này KHÔNG lưu hóa đơn)
	                FormKhachHang form = new FormKhachHang(currentMaNV, cartItems);
	                form.setVisible(true);

	                if (form.isDaXacNhan()) {
	                    // Tạo và lưu hóa đơn đúng MỘT lần tại đây (mã HĐ sinh trong transaction)
	                    HoaDon hoaDon = new HoaDon(null, new NhanVien(currentMaNV), form.getSelectedKhachHang(),
	                            LocalDate.now());
	                    hoaDon.getDanhSachChiTiet().addAll(cartItems);
	                    new HoaDon_DAO().addHoaDon(hoaDon);

	                    clearCart();
	                    showInvoiceDialog(hoaDon);
	                }
	            } catch (Exception ex) {
	                JOptionPane.showMessageDialog(null, "Lỗi: " + ex.getMessage());
	            }
	        }
	    }
	}

	private void doiMatKhau() {
		String matKhauCu = new String(txtMatKhauOld.getPassword());
		String matKhauMoi = new String(txtMatKhau.getPassword());
		String xacNhan = new String(txtMatKhauConfirm.getPassword());

		if (matKhauCu.isEmpty() || matKhauMoi.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu cũ và mật khẩu mới!");
			return;
		}
		if (matKhauMoi.trim().length() < 6) {
			JOptionPane.showMessageDialog(this, "Mật khẩu mới phải có ít nhất 6 ký tự!");
			return;
		}
		if (!matKhauMoi.equals(xacNhan)) {
			JOptionPane.showMessageDialog(this, "Mật khẩu xác nhận không khớp!");
			return;
		}
		NhanVien_DAO nvDAO = new NhanVien_DAO();
		try {
			if (!nvDAO.checkLogin(currentMaNV, matKhauCu)) {
				JOptionPane.showMessageDialog(this, "Mật khẩu cũ sai!");
				return;
			}
			nvDAO.doiMatKhau(currentMaNV, matKhauMoi);
			JOptionPane.showMessageDialog(this, "Đổi mật khẩu thành công!");
			txtMatKhauOld.setText("");
			txtMatKhau.setText("");
			txtMatKhauConfirm.setText("");
			loadDataToPanelAdjustInfo();
		} catch (Exception e1) {
			e1.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi đổi mật khẩu: " + e1.getMessage());
		}
	}

	private void addProductToCart(String maSP) {
		try {
			SanPham_DAO spDAO = new SanPham_DAO();
			SanPham sp = spDAO.getSanPhamByID(maSP);
			if (sp == null) {
				JOptionPane.showMessageDialog(null, "Sản phẩm không tồn tại!");
				return;
			}

			// Check if product already exists in cart
			for (int i = 0; i < modelGioHang.getRowCount(); i++) {
				if (modelGioHang.getValueAt(i, 0).equals(maSP)) {
					int currentQuantity = Integer.parseInt(modelGioHang.getValueAt(i, 3).toString());
					modelGioHang.setValueAt(currentQuantity + 1, i, 3);
					modelGioHang.setValueAt(sp.getGiaBan() * (currentQuantity + 1), i, 4);
					updateTotalAmount();
					txtMaSPGioHang.setText("");
					return;
				}
			}

			// Add new product to cart
			modelGioHang.addRow(new Object[] { sp.getMaSP(), sp.getTenSP(), sp.getGiaBan(), 1, sp.getGiaBan() });
			updateTotalAmount();
			txtMaSPGioHang.setText("");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Lỗi: " + e.getMessage());
		}
	}

	private void updateTotalAmount() {
		double total = 0;
		for (int i = 0; i < modelGioHang.getRowCount(); i++) {
			total += Double.parseDouble(modelGioHang.getValueAt(i, 4).toString());
		}
		lblTongTien.setText("Tổng tiền: " + String.format("%,.0f", total) + " VNĐ");
	}

	private void clearCart() {
		modelGioHang.setRowCount(0);
		updateTotalAmount();
	}

	

	private static String moTaKhachHang(HoaDon hoaDon) {
		KhachHang kh = hoaDon.getKhachHang();
		if (kh == null) {
			return "Khách lẻ";
		}
		return kh.getTenKH() + " - " + kh.getSDT();
	}
}