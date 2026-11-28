/*
* @ (#) ChiTietHoaDon_DAO.java     1.0   4/26/2025
*
* Copyright (c) 2025 IUH. All rights reserved.
*/
package dao;

/*
* @description:
* @author: Quoc Nguyen
* @date:  4/26/2025
* @version:   1.0
*/
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import connectDB.ConnectDB;
import entity.ChiTietHoaDon;

public class ChiTietHoaDon_DAO {

    public List<ChiTietHoaDon> getChiTietByMaHD(String maHD) throws Exception {
        return new HoaDon_DAO().getChiTietHoaDonByMaHD(maHD);
    }

    public void addChiTietHoaDon(String maHD, ChiTietHoaDon ct) throws Exception {
        String sql = "INSERT INTO ChiTietHoaDon (maHD, maSP, soLuong) VALUES (?, ?, ?)";
        Connection conn = ConnectDB.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maHD);
            stmt.setString(2, ct.getSanPham().getMaSP());
            stmt.setInt(3, ct.getSoLuong());
            stmt.executeUpdate();
        }
    }
}
