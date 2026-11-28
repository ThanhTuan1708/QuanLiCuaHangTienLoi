package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.SanPham;

public class SanPham_DAO {
    public SanPham_DAO() {
    }

    private static SanPham map(ResultSet rs) throws Exception {
        return new SanPham(rs.getString("maSP"), rs.getString("tenSP"), rs.getDouble("giaBan"), rs.getString("loaiSP"));
    }

    public List<SanPham> getAllSanPham() throws Exception {
        List<SanPham> dsSanPham = new ArrayList<>();
        String sql = "SELECT maSP, tenSP, giaBan, loaiSP FROM SanPham ORDER BY maSP";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                dsSanPham.add(map(rs));
            }
        } catch (SQLException e) {
            throw new Exception("Lỗi khi lấy danh sách sản phẩm: " + e.getMessage(), e);
        }
        return dsSanPham;
    }

    public SanPham getSanPhamByID(String maSP) throws Exception {
        String sql = "SELECT maSP, tenSP, giaBan, loaiSP FROM SanPham WHERE maSP = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maSP);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return map(rs);
                }
            }
        } catch (SQLException e) {
            throw new Exception("Lỗi khi lấy sản phẩm: " + e.getMessage(), e);
        }
        return null;
    }

    public void addSanPham(SanPham sp) throws Exception {
        String sql = "INSERT INTO SanPham (maSP, tenSP, giaBan, loaiSP) VALUES (?, ?, ?, ?)";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, sp.getMaSP());
            stmt.setString(2, sp.getTenSP());
            stmt.setDouble(3, sp.getGiaBan());
            stmt.setString(4, sp.getLoaiSP());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Lỗi khi thêm sản phẩm: " + e.getMessage(), e);
        }
    }

    /** Cập nhật tên, giá, loại. Mã sản phẩm là khóa chính nên không được đổi. */
    public boolean updateSanPham(SanPham sp) throws Exception {
        String sql = "UPDATE SanPham SET tenSP = ?, giaBan = ?, loaiSP = ? WHERE maSP = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, sp.getTenSP());
            stmt.setDouble(2, sp.getGiaBan());
            stmt.setString(3, sp.getLoaiSP());
            stmt.setString(4, sp.getMaSP());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new Exception("Lỗi khi cập nhật sản phẩm: " + e.getMessage(), e);
        }
    }

    /** Sản phẩm đã xuất hiện trong hóa đơn nào chưa (nếu có thì không được xóa). */
    public boolean isSanPhamDaBan(String maSP) throws Exception {
        String sql = "SELECT TOP 1 1 FROM ChiTietHoaDon WHERE maSP = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maSP);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean deleteSanPham(String maSP) throws Exception {
        String sql = "DELETE FROM SanPham WHERE maSP = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maSP);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new Exception("Lỗi khi xóa sản phẩm: " + e.getMessage(), e);
        }
    }

    public List<SanPham> getTop5SanPhamMuaNhieuNhat() throws Exception {
        List<SanPham> topSanPham = new ArrayList<>();
        String sql = "SELECT TOP 5 sp.maSP, sp.tenSP, sp.giaBan, sp.loaiSP, SUM(ct.soLuong) AS tongSoLuong "
                + "FROM SanPham sp JOIN ChiTietHoaDon ct ON sp.maSP = ct.maSP "
                + "GROUP BY sp.maSP, sp.tenSP, sp.giaBan, sp.loaiSP "
                + "ORDER BY tongSoLuong DESC";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                SanPham sp = map(rs);
                sp.setTongSoLuong(rs.getInt("tongSoLuong"));
                topSanPham.add(sp);
            }
        } catch (SQLException e) {
            throw new Exception("Lỗi khi lấy top 5 sản phẩm mua nhiều nhất: " + e.getMessage(), e);
        }
        return topSanPham;
    }
}
