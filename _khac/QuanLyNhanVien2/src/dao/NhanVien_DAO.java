package dao;

import connectDB.ConnectDB;
import entity.NhanVien;
import entity.PhongBan;

import java.sql.*;
import java.util.ArrayList;

public class NhanVien_DAO {
    public ArrayList<NhanVien> dsnv;
    public NhanVien_DAO(){
        dsnv = new ArrayList<NhanVien>();
    }
    public ArrayList<NhanVien> getalltbNhanVien(){
        try{
            Connection con = ConnectDB.getInstance().getConnection();
            String sql = "Select * from NhanVien";
            Statement statement =con.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            while (rs.next()){
                String manv = rs.getString(1);
                String hoten = rs.getString(2);
                int tuoi = rs.getInt(3);
                PhongBan pBan = new PhongBan(rs.getString(4));
                double tien = rs.getDouble(5);
                NhanVien s = new NhanVien(manv, hoten, tuoi, pBan, tien);
                dsnv.add(s);

            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return dsnv;
    }
    public boolean isExist(String maNV){
        try{
            Connection con = ConnectDB.getInstance().getConnection();
            String sql = "select count(*) from NhanVien where maNV = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1 , maNV);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public boolean create(NhanVien nv){
        Connection con= ConnectDB.getInstance().getConnection();
        PreparedStatement stmt = null;
        int n=0;
        try{
            String sql = "Insert into NhanVien values(? , ? , ? , ? , ?)";
            stmt = con.prepareStatement(sql);
            stmt.setString(1, nv.getMaNV());
            stmt.setString(2, nv.getTen());
            stmt.setInt(3, nv.getTuoi());
            stmt.setString(4, nv.getPhong().getMaPhong());
            stmt.setDouble(5, nv.getTienLuong());
            n=stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return n>0;
    }
    public boolean delete(String maNV){
        Connection con = ConnectDB.getInstance().getConnection();
        PreparedStatement stmt = null;
        int n =0;
        try{
            String sql = "delete from NhanVien where maNV = ?";
            stmt = con.prepareStatement(sql);
            stmt.setString(1 , maNV);
            n=stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return n>0;
    }
    public boolean update(NhanVien nv){
        Connection con = ConnectDB.getInstance().getConnection();
        PreparedStatement stmt = null;
        int n =0;
        try{
            String sql = "update NhanVien set hoTen = ? , tuoi = ? , maPhong = ? , tienLuong = ? where maNV = ?";
            stmt = con.prepareStatement(sql);
            stmt.setString(1 , nv.getTen());
            stmt.setInt(2 , nv.getTuoi());
            stmt.setString(3, nv.getPhong().getMaPhong());
            stmt.setDouble(4 , nv.getTienLuong());
            stmt.setString(5 , nv.getMaNV());
            n = stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return n>0;
    }

}
