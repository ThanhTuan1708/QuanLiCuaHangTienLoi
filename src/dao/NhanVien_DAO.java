package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.NhanVien;

public class NhanVien_DAO {
    private static final String COLUMNS = "maNV, matKhau, tenNV, ngaySinh, SDT, cccd";

    public NhanVien_DAO() {
    }

    private static NhanVien map(ResultSet rs) throws SQLException {
        java.sql.Date ngaySinh = rs.getDate("ngaySinh");
        return new NhanVien(rs.getString("maNV"), rs.getString("matKhau"), rs.getString("tenNV"),
                ngaySinh == null ? null : ngaySinh.toLocalDate(), rs.getString("SDT"), rs.getString("cccd"));
    }

    public boolean checkLogin(String maNV, String matKhau) throws SQLException {
        String sql = "SELECT 1 FROM NhanVien WHERE maNV = ? AND matKhau = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maNV);
            stmt.setString(2, matKhau);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public List<NhanVien> getAllNhanVien() throws Exception {
        List<NhanVien> dsNhanVien = new ArrayList<>();
        String sql = "SELECT " + COLUMNS + " FROM NhanVien ORDER BY maNV";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                dsNhanVien.add(map(rs));
            }
        }
        return dsNhanVien;
    }

    public NhanVien getNhanVienByID(String maNV) throws Exception {
        String sql = "SELECT " + COLUMNS + " FROM NhanVien WHERE maNV = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maNV);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public void addNhanVien(NhanVien nv) throws Exception {
        String sql = "INSERT INTO NhanVien (" + COLUMNS + ") VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nv.getMaNV());
            stmt.setString(2, nv.getMatKhau());
            stmt.setString(3, nv.getTenNV());
            stmt.setDate(4, java.sql.Date.valueOf(nv.getNgaySinh()));
            stmt.setString(5, nv.getSDT());
            stmt.setString(6, nv.getCccd());
            stmt.executeUpdate();
        }
    }

    /** Cập nhật thông tin nhân viên có mã maNV (mã nhân viên không đổi). */
    public void editNhanVienByID(String maNV, NhanVien nv) throws Exception {
        String sql = "UPDATE NhanVien SET matKhau = ?, tenNV = ?, ngaySinh = ?, SDT = ?, cccd = ? WHERE maNV = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nv.getMatKhau());
            stmt.setString(2, nv.getTenNV());
            stmt.setDate(3, java.sql.Date.valueOf(nv.getNgaySinh()));
            stmt.setString(4, nv.getSDT());
            stmt.setString(5, nv.getCccd());
            stmt.setString(6, maNV);
            if (stmt.executeUpdate() == 0) {
                throw new Exception("Không tìm thấy nhân viên với mã: " + maNV);
            }
        }
    }

    public void updateNhanVien(NhanVien nv) throws Exception {
        editNhanVienByID(nv.getMaNV(), nv);
    }

    public void doiMatKhau(String maNV, String matKhauMoi) throws Exception {
        String sql = "UPDATE NhanVien SET matKhau = ? WHERE maNV = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, matKhauMoi);
            stmt.setString(2, maNV);
            if (stmt.executeUpdate() == 0) {
                throw new Exception("Không tìm thấy nhân viên với mã: " + maNV);
            }
        }
    }

    /** Nhân viên đã lập hóa đơn nào chưa (nếu có thì không được xóa). */
    public boolean coHoaDon(String maNV) throws SQLException {
        String sql = "SELECT TOP 1 1 FROM HoaDon WHERE maNV = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maNV);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean deleteNhanVien(String maNV) throws SQLException {
        String sql = "DELETE FROM NhanVien WHERE maNV = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maNV);
            return stmt.executeUpdate() > 0;
        }
    }
}
