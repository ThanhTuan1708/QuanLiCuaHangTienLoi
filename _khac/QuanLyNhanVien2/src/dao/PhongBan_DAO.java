package dao;

import connectDB.ConnectDB;
import entity.PhongBan;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class PhongBan_DAO {
    public ArrayList<PhongBan> getalltbPhongBan(){
        ArrayList<PhongBan> dsphong = new ArrayList<PhongBan>();
        try{
            ConnectDB.getInstance();
            Connection con = ConnectDB.getConnection();
            String sql =  "Select * from PhongBan";
            Statement statement = con.createStatement();
            ResultSet rs =  statement.executeQuery(sql);
            while(rs.next()) {
                String maPhong = rs.getString(1);
                String ten = rs.getString(2);
                PhongBan p = new PhongBan(maPhong, ten);
                dsphong.add(p);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return dsphong;
    }
}
