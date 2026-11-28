package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import connectDB.ConnectDB;
import entity.ChiTietHoaDon;
import entity.HoaDon;
import entity.KhachHang;
import entity.NhanVien;
import entity.SanPham;

public class HoaDon_DAO {

    /** Lấy hóa đơn kèm nhân viên, khách hàng và chi tiết trong MỘT câu truy vấn. */
    private static final String SELECT_HOA_DON_DAY_DU =
            "SELECT hd.maHD, hd.ngayLapHD, hd.maNV, nv.tenNV, hd.maKH, kh.tenKH, kh.SDT AS sdtKH, kh.diemTichLuy, "
            + "ct.maSP, ct.soLuong, sp.tenSP, sp.giaBan, sp.loaiSP "
            + "FROM HoaDon hd "
            + "LEFT JOIN NhanVien nv ON hd.maNV = nv.maNV "
            + "LEFT JOIN KhachHang kh ON hd.maKH = kh.maKH "
            + "LEFT JOIN ChiTietHoaDon ct ON hd.maHD = ct.maHD "
            + "LEFT JOIN SanPham sp ON ct.maSP = sp.maSP ";

    public HoaDon_DAO() {
    }

    public List<HoaDon> getAllHoaDon() throws Exception {
        String sql = SELECT_HOA_DON_DAY_DU + "ORDER BY LEN(hd.maHD), hd.maHD";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            return mapHoaDon(rs);
        }
    }

    /** Danh sách hóa đơn dùng cho màn hình thống kê (đầy đủ chi tiết để tính tổng tiền). */
    public List<HoaDon> getThongKeHoaDon() throws Exception {
        return getAllHoaDon();
    }

    public HoaDon getHoaDonByID(String maHD) throws Exception {
        String sql = SELECT_HOA_DON_DAY_DU + "WHERE hd.maHD = ?";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maHD);
            try (ResultSet rs = stmt.executeQuery()) {
                List<HoaDon> ds = mapHoaDon(rs);
                return ds.isEmpty() ? null : ds.get(0);
            }
        }
    }

    public List<ChiTietHoaDon> getChiTietHoaDonByMaHD(String maHD) throws Exception {
        HoaDon hd = getHoaDonByID(maHD);
        return hd == null ? new ArrayList<>() : hd.getDanhSachChiTiet();
    }

    private static List<HoaDon> mapHoaDon(ResultSet rs) throws Exception {
        Map<String, HoaDon> map = new LinkedHashMap<>();
        while (rs.next()) {
            String maHD = rs.getString("maHD");
            HoaDon hd = map.get(maHD);
            if (hd == null) {
                NhanVien nv = new NhanVien(rs.getString("maNV"));
                nv.setTenNV(rs.getString("tenNV"));

                KhachHang kh = null;
                String maKH = rs.getString("maKH");
                if (maKH != null) {
                    kh = new KhachHang(maKH, rs.getString("tenKH"), rs.getString("sdtKH"), rs.getInt("diemTichLuy"));
                }

                hd = new HoaDon(maHD, nv, kh, rs.getDate("ngayLapHD").toLocalDate());
                map.put(maHD, hd);
            }

            String maSP = rs.getString("maSP");
            if (maSP != null) {
                SanPham sp = new SanPham(maSP, rs.getString("tenSP"), rs.getDouble("giaBan"), rs.getString("loaiSP"));
                hd.themChiTiet(new ChiTietHoaDon(sp, rs.getInt("soLuong")));
            }
        }
        return new ArrayList<>(map.values());
    }

    /**
     * Lưu hóa đơn + chi tiết + cộng điểm tích lũy cho khách hàng trong cùng một transaction.
     * Nếu hóa đơn chưa có mã, mã sẽ được sinh tự động và gán lại vào đối tượng hd.
     */
    public boolean addHoaDon(HoaDon hd) throws Exception {
        if (hd.getDanhSachChiTiet().isEmpty()) {
            throw new Exception("Hóa đơn phải có ít nhất một sản phẩm.");
        }
        Connection conn = ConnectDB.getConnection();
        boolean oldAutoCommit = conn.getAutoCommit();
        try {
            conn.setAutoCommit(false);

            if (hd.getMaHD() == null || hd.getMaHD().trim().isEmpty()) {
                hd.setMaHD(nextMaHoaDon(conn));
            } else if (exists(conn, hd.getMaHD())) {
                throw new SQLException("Mã hóa đơn " + hd.getMaHD() + " đã tồn tại.");
            }

            String sqlHD = "INSERT INTO HoaDon (maHD, maNV, maKH, ngayLapHD) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sqlHD)) {
                stmt.setString(1, hd.getMaHD());
                stmt.setString(2, hd.getNhanVien().getMaNV());
                stmt.setString(3, hd.getKhachHang() == null ? null : hd.getKhachHang().getMaKH());
                stmt.setDate(4, Date.valueOf(hd.getNgayLapHD()));
                stmt.executeUpdate();
            }

            String sqlCT = "INSERT INTO ChiTietHoaDon (maHD, maSP, soLuong) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sqlCT)) {
                for (ChiTietHoaDon ct : hd.getDanhSachChiTiet()) {
                    stmt.setString(1, hd.getMaHD());
                    stmt.setString(2, ct.getSanPham().getMaSP());
                    stmt.setInt(3, ct.getSoLuong());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }

            int diemCong = hd.tinhDiemTichLuy();
            if (hd.getKhachHang() != null && diemCong > 0) {
                String sqlDiem = "UPDATE KhachHang SET diemTichLuy = diemTichLuy + ? WHERE maKH = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sqlDiem)) {
                    stmt.setInt(1, diemCong);
                    stmt.setString(2, hd.getKhachHang().getMaKH());
                    stmt.executeUpdate();
                }
                hd.getKhachHang().setDiemTichLuy(hd.getKhachHang().getDiemTichLuy() + diemCong);
            }

            conn.commit();
            return true;
        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (SQLException ignored) {
                // giữ lỗi gốc
            }
            throw new Exception("Lỗi khi lưu hóa đơn: " + e.getMessage(), e);
        } finally {
            conn.setAutoCommit(oldAutoCommit);
        }
    }

    /** Sinh mã hóa đơn kế tiếp (HDxxx). Chỉ để hiển thị trước; addHoaDon sẽ tự sinh nếu mã rỗng. */
    public String generateMaHoaDon() throws Exception {
        return nextMaHoaDon(ConnectDB.getConnection());
    }

    private static String nextMaHoaDon(Connection conn) throws SQLException {
        // So sánh theo SỐ để HD1000 > HD999 (so sánh chuỗi sẽ sai).
        String sql = "SELECT MAX(CAST(SUBSTRING(maHD, 3, 10) AS INT)) FROM HoaDon WITH (UPDLOCK, HOLDLOCK) "
                + "WHERE maHD LIKE 'HD%' AND ISNUMERIC(SUBSTRING(maHD, 3, 10)) = 1";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            int next = 1;
            if (rs.next()) {
                next = rs.getInt(1) + 1;
            }
            return String.format("HD%03d", next);
        }
    }

    private static boolean exists(Connection conn, String maHD) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement("SELECT 1 FROM HoaDon WHERE maHD = ?")) {
            stmt.setString(1, maHD);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }
}
