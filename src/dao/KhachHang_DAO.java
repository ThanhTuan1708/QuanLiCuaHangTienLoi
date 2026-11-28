package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.KhachHang;

public class KhachHang_DAO {
    public KhachHang_DAO() {
    }

    private static KhachHang map(ResultSet rs) throws Exception {
        return new KhachHang(rs.getString("maKH"), rs.getString("tenKH"), rs.getString("SDT"), rs.getInt("diemTichLuy"));
    }

    public List<KhachHang> getAllKhachHang() throws Exception {
        List<KhachHang> dsKhachHang = new ArrayList<>();
        String sql = "SELECT maKH, tenKH, SDT, diemTichLuy FROM KhachHang ORDER BY maKH";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                dsKhachHang.add(map(rs));
            }
        }
        return dsKhachHang;
    }

    public KhachHang getKhachHangByID(String maKH) throws Exception {
        String sql = "SELECT maKH, tenKH, SDT, diemTichLuy FROM KhachHang WHERE maKH = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maKH);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public KhachHang getKhachHangBySDT(String sdt) throws Exception {
        String sql = "SELECT TOP 1 maKH, tenKH, SDT, diemTichLuy FROM KhachHang WHERE SDT = ? ORDER BY maKH";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, sdt);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    /** Sinh mã khách hàng kế tiếp dạng KHxxx (so sánh theo số, không theo chuỗi). */
    public String generateMaKH() throws Exception {
        String sql = "SELECT MAX(CAST(SUBSTRING(maKH, 3, 10) AS INT)) FROM KhachHang "
                + "WHERE maKH LIKE 'KH%' AND ISNUMERIC(SUBSTRING(maKH, 3, 10)) = 1";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            int next = 1;
            if (rs.next()) {
                next = rs.getInt(1) + 1; // getInt trả về 0 nếu NULL
            }
            return String.format("KH%03d", next);
        }
    }

    public void addKhachHang(KhachHang kh) throws Exception {
        String sql = "INSERT INTO KhachHang (maKH, tenKH, SDT, diemTichLuy) VALUES (?, ?, ?, ?)";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, kh.getMaKH());
            stmt.setString(2, kh.getTenKH());
            stmt.setString(3, kh.getSDT());
            stmt.setInt(4, kh.getDiemTichLuy());
            stmt.executeUpdate();
        }
    }

    public void updateKhachHang(KhachHang kh) throws Exception {
        String sql = "UPDATE KhachHang SET tenKH = ?, SDT = ? WHERE maKH = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, kh.getTenKH());
            stmt.setString(2, kh.getSDT());
            stmt.setString(3, kh.getMaKH());
            stmt.executeUpdate();
        }
    }

    public void deleteKhachHang(String maKH) throws Exception {
        String sql = "DELETE FROM KhachHang WHERE maKH = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maKH);
            stmt.executeUpdate();
        }
    }

    public List<KhachHang> getTop5KH() throws Exception {
        List<KhachHang> dsKhachHang = new ArrayList<>();
        String sql = "SELECT TOP 5 maKH, tenKH, SDT, diemTichLuy FROM KhachHang ORDER BY diemTichLuy DESC, maKH";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                dsKhachHang.add(map(rs));
            }
        }
        return dsKhachHang;
    }
}
