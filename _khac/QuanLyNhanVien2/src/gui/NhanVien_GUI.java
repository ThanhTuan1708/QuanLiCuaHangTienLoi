package gui;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import connectDB.ConnectDB;
import dao.NhanVien_DAO;
import dao.PhongBan_DAO;
import entity.NhanVien;
import entity.PhongBan;

public class NhanVien_GUI extends JFrame implements ActionListener , MouseListener {

    private JTable table;
    private JTextField txtMaNV;
    private JTextField txthoTen;
    private JTextField txtTuoi;
    private JTextField txtTienLuong;
    private JTextField txtTim;
    private JButton btnTim;
    private JButton btnThem;
    private JButton btnXoa;
    private JButton btnLuu;
    private JButton btnXoaTrang;
    private DefaultTableModel tableModel;
    private JLabel lblPhong;
    private JComboBox cboPhong;
    private JButton btnSua;
    private NhanVien_DAO nv_dao;
    private PhongBan_DAO pb_dao;


    public NhanVien_GUI() {

        ConnectDB.getInstance().connect();
        nv_dao = new NhanVien_DAO();
        pb_dao = new PhongBan_DAO();


        setTitle("^-^");
        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel pnlNorth;
        add(pnlNorth = new JPanel(), BorderLayout.NORTH);
        JLabel lblTieuDe;
        pnlNorth.add(lblTieuDe = new JLabel("THÔNG TIN NHÂN VIÊN"));
        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 20));
        lblTieuDe.setForeground(Color.BLUE);

        Box b = Box.createVerticalBox();

        Box b1, b2, b3, b4, b5;
        JLabel lblMaNV, lblhoTen, lblTuoi, lblTienLuong;

        b.add(b1 = Box.createHorizontalBox());
        b.add(Box.createVerticalStrut(10));
        b1.add(lblMaNV = new JLabel("Mã nhân viên: "));
        b1.add(txtMaNV = new JTextField());

        b.add(b2 = Box.createHorizontalBox());
        b.add(Box.createVerticalStrut(10));
        b2.add(lblhoTen = new JLabel("Họ tên: "));
        b2.add(txthoTen = new JTextField());

        b.add(b3 = Box.createHorizontalBox());
        b.add(Box.createVerticalStrut(10));
        b3.add(lblTuoi = new JLabel("Tuổi: "));
        b3.add(txtTuoi = new JTextField());
        b.add(b4 = Box.createHorizontalBox());
        b.add(Box.createVerticalStrut(10));

        b4.add(lblPhong = new JLabel("Mã phòng: "));

        b4.add(cboPhong = new JComboBox<String>());
        cboPhong.setEditable(true);
        ArrayList<PhongBan> listPB = pb_dao.getalltbPhongBan();
        for (PhongBan p : listPB) {
            cboPhong.addItem(p.getMaPhong());
        }


        b4.add(lblTienLuong = new JLabel("Tiền lương: "));
        b4.add(txtTienLuong = new JTextField());

        lblhoTen.setPreferredSize(lblMaNV.getPreferredSize());
        lblPhong.setPreferredSize(lblMaNV.getPreferredSize());
        lblTuoi.setPreferredSize(lblMaNV.getPreferredSize());

        b.add(b5 = Box.createHorizontalBox());
        b.add(Box.createVerticalStrut(10));
        String[] headers = "MaNV;Họ tên;Tuổi;Phòng;Tiền lương".split(";");
        tableModel = new DefaultTableModel(headers, 0);
        JScrollPane scroll = new JScrollPane();
        scroll.setViewportView(table = new JTable(tableModel));
        table.setRowHeight(25);
        table.setAutoCreateRowSorter(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_NEXT_COLUMN);

        b5.add(scroll);
        add(b, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        add(split, BorderLayout.SOUTH);
        JPanel pnlLeft, pnlRight;
        split.add(pnlLeft = new JPanel());
        split.add(pnlRight = new JPanel());

        pnlLeft.add(new JLabel("Nhập mã số cần tìm: "));
        pnlLeft.add(txtTim = new JTextField(10));
        pnlLeft.add(btnTim = new JButton("Tìm"));

        pnlRight.add(btnThem = new JButton("Thêm"));
        pnlRight.add(btnSua = new JButton("Sửa"));
        pnlRight.add(btnXoa = new JButton("Xóa"));
        pnlRight.add(btnLuu = new JButton("Lưu"));

        btnThem.addActionListener(this);
        btnLuu.addActionListener(this);
        btnXoa.addActionListener(this);
        btnSua.addActionListener(this);
        btnTim.addActionListener(this);
        table.addMouseListener(this);

        DocDuLieuDatabaseVaoTable();
    }
    public void DocDuLieuDatabaseVaoTable(){
        NhanVien_DAO ds = new NhanVien_DAO();
        List<NhanVien> list = ds.getalltbNhanVien();
        for(NhanVien s : list){
            String[] rowdata = {s.getMaNV() , s.getTen() ,
                    String.valueOf(s.getTuoi()), s.getPhong().getMaPhong() , String.valueOf(s.getTienLuong())};
            tableModel.addRow(rowdata);
        }
        table.setModel(tableModel);
    }

    public void ThemNV(){
        String ma = txtMaNV.getText().trim();
        String hoTen = txthoTen.getText().trim();
        int tuoi = Integer.parseInt(txtTuoi.getText().trim());
        double tienLuong = Double.parseDouble(txtTienLuong.getText().trim());
        String phongBan = cboPhong.getSelectedItem().toString();
        PhongBan pb = new PhongBan(phongBan);
        NhanVien nv = new NhanVien(ma, hoTen, tuoi, pb, tienLuong);
        if(nv_dao.isExist(ma)){
            JOptionPane.showMessageDialog(this , "Mã nhân viên đã tồn tại");
            return;
        }
        try{
                nv_dao.create(nv);
                String[] rowdata = {nv.getMaNV(), nv.getTen(), String.valueOf(nv.getTuoi()),
                        nv.getPhong().getMaPhong(), String.valueOf(nv.getTienLuong())};
                tableModel.addRow(rowdata);
                JOptionPane.showMessageDialog(this, "Thêm thành công!");
                XoaTrang();
                return;


        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi thêm nhân viên!");
            e.printStackTrace();
        }
    }
    public void XoaNV (){
        int row = table.getSelectedRow();
        if(row >=0){
            int confirm = JOptionPane.showConfirmDialog(this , "Bạn có muốn xóa nhân viên này");
            if(confirm == JOptionPane.YES_OPTION){
                String maNV = (String) tableModel.getValueAt(row , 0);
                if(nv_dao.delete(maNV)){
                    tableModel.removeRow(row);
                    JOptionPane.showMessageDialog(this , "Xoá thành công");
                    XoaTrang();
                    return;
                }
            }
        }
    }

    public void SuaNV(){
        int row = table.getSelectedRow();
        String ma= txtMaNV.getText().trim();
        String ten = txthoTen.getText().trim();
        int tuoi = Integer.parseInt(txtTuoi.getText());
        String phongBan = cboPhong.getSelectedItem().toString();
        double tienLuong = Double.parseDouble(txtTienLuong.getText());
        PhongBan pBan = new PhongBan(phongBan);
        NhanVien nv = new NhanVien(ma , ten , tuoi , pBan , tienLuong);
        if(row >=0){
            if(nv_dao.update(nv)){
                tableModel.setValueAt(nv.getTen() , row , 1);
                tableModel.setValueAt(nv.getTuoi(), row , 2);
                tableModel.setValueAt(nv.getPhong().getMaPhong() , row , 3);
                tableModel.setValueAt(nv.getTienLuong() , row , 4);
                JOptionPane.showMessageDialog(this, "Sửa thành công!");
            }
        }
    }
    public void timNV(){
        String maNV = txtTim.getText().trim();
        if(maNV.isEmpty()){
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã nhân viên cần tìm!");
            return;
        }
        ArrayList<NhanVien> dsnv = nv_dao.getalltbNhanVien();
        boolean found = false;
        for(NhanVien nv : dsnv){
            if(nv.getMaNV().equals(maNV)){
                txtMaNV.setText(nv.getMaNV());
                txthoTen.setText(nv.getTen());
                txtTuoi.setText(String.valueOf(nv.getTuoi()));
                txtTienLuong.setText(String.valueOf(nv.getTienLuong()));
                cboPhong.setSelectedItem(nv.getPhong().getMaPhong());
                JOptionPane.showMessageDialog(this , "Tìm thấy nhân viên có mã : " + maNV);
                found = true;
                break;
            }
        }
        if(!found){
            JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên có mã : " + maNV);
        }
    }
    public void XoaTrang(){
        txtMaNV.setText("");
        txthoTen.setText("");
        txtTim.setText("");
        txtTuoi.setText("");
        txtTienLuong.setText("");
        cboPhong.setSelectedIndex(0);
        txtMaNV.requestFocus();
    }
    public static void main(String[] args) {
        new NhanVien_GUI().setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource().equals(btnThem)){
            ThemNV();
        }else if(e.getSource().equals(btnXoa)){
            XoaNV();
        } else if (e.getSource().equals(btnSua)) {
            SuaNV();
        } else if (e.getSource().equals(btnSua)) {
            SuaNV();
        } else if (e.getSource().equals(btnTim)) {
            timNV();
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
            int row = table.getSelectedRow();
        if (row >= 0) {
            txtMaNV.setText(table.getValueAt(row, 0).toString());
            txthoTen.setText(table.getValueAt(row, 1).toString());
            txtTuoi.setText(table.getValueAt(row, 2).toString().trim());
            cboPhong.setSelectedItem(table.getValueAt(row, 3).toString());
            txtTienLuong.setText(table.getValueAt(row, 4).toString());
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}