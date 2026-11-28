package entity;

public class NhanVien {
    private String maNV;
    private String ten;
    private int tuoi;
    private PhongBan phong;
    private double tienLuong;
    public NhanVien(String maNV, String ten, int tuoi, PhongBan phong, double tienLuong) {
        this.maNV = maNV;
        this.ten = ten;
        this.tuoi = tuoi;
        this.phong = phong;
        this.tienLuong = tienLuong;
    }
    public NhanVien(String maNV) {
        this.maNV = maNV;
    }
    public String getMaNV() {
        return maNV;
    }
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    public String getTen() {
        return ten;
    }
    public void setTen(String ten) {
        this.ten = ten;
    }
    public int getTuoi() {
        return tuoi;
    }
    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }
    public PhongBan getPhong() {
        return phong;
    }
    public void setPhong(PhongBan phong) {
        this.phong = phong;
    }
    public double getTienLuong() {
        return tienLuong;
    }
    public void setTienLuong(double tienLuong) {
        this.tienLuong = tienLuong;
    }
    @Override
    public String toString() {
        return "NhanVien [maNV=" + maNV + ", ten=" + ten + ", tuoi=" + tuoi + ", phong=" + phong + ", tienLuong="
                + tienLuong + "]";
    }


}
