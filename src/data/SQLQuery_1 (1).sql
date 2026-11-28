-- XÓA database cũ nếu có
USE master;
GO

IF EXISTS (SELECT name FROM sys.databases WHERE name = N'QuanLyCuaHangTienLoi')
BEGIN
    ALTER DATABASE QuanLyCuaHangTienLoi SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE QuanLyCuaHangTienLoi;
END
GO

-- TẠO LẠI database
CREATE DATABASE QuanLyCuaHangTienLoi;
GO

USE QuanLyCuaHangTienLoi;
GO

-- TẠO BẢNG

CREATE TABLE NhanVien (
    maNV VARCHAR(10) PRIMARY KEY,
    matKhau VARCHAR(255) NOT NULL,
    tenNV NVARCHAR(100) NOT NULL,
    ngaySinh DATE NOT NULL,
    SDT VARCHAR(10) NOT NULL,
    cccd VARCHAR(12)
);

CREATE TABLE KhachHang (
    maKH VARCHAR(10) PRIMARY KEY,
    tenKH NVARCHAR(100) NOT NULL,
    SDT VARCHAR(10) NOT NULL,
    diemTichLuy INT DEFAULT 0 CHECK (diemTichLuy >= 0)
);

CREATE TABLE SanPham (
    maSP VARCHAR(10) PRIMARY KEY,
    tenSP NVARCHAR(100) NOT NULL,
    giaBan FLOAT NOT NULL CHECK (giaBan >= 0),
    loaiSP NVARCHAR(50) NOT NULL CHECK (loaiSP IN (N'Thực phẩm', N'Đồ uống', N'Hàng gia dụng'))
);

CREATE TABLE HoaDon (
    maHD VARCHAR(10) PRIMARY KEY,
    maNV VARCHAR(10) NOT NULL,
    maKH VARCHAR(10) NULL,
    ngayLapHD DATE NOT NULL,
    FOREIGN KEY (maNV) REFERENCES NhanVien(maNV),
    FOREIGN KEY (maKH) REFERENCES KhachHang(maKH)
);

CREATE TABLE ChiTietHoaDon (
    maHD VARCHAR(10),
    maSP VARCHAR(10),
    soLuong INT NOT NULL CHECK (soLuong > 0),
    PRIMARY KEY (maHD, maSP),
    FOREIGN KEY (maHD) REFERENCES HoaDon(maHD),
    FOREIGN KEY (maSP) REFERENCES SanPham(maSP)
);
GO

--------------------------------------------------------------------------------

-- THÊM DỮ LIỆU

-- 5 nhân viên mẫu
INSERT INTO NhanVien (maNV, matKhau, tenNV, ngaySinh, SDT, cccd)
VALUES
('NV001', 'nvpass1', N'Nguyễn Thị Lan', '1990-05-15', '0911111111', '012345678901'),
('NV002', 'nvpass2', N'Trần Minh Hoàng', '1988-08-22', '0922222222', '012345678902'),
('NV003', 'nvpass3', N'Lê Quang Hiếu', '1992-03-10', '0933333333', '012345678903'),
('NV004', 'nvpass4', N'Phạm Thu Trang', '1995-07-01', '0944444444', '012345678904'),
('NV005', 'nvpass5', N'Vũ Thành Mai', '1991-11-05', '0955555555', '012345678905');
GO

-- 10 khách hàng cụ thể
INSERT INTO KhachHang (maKH, tenKH, SDT, diemTichLuy)
VALUES
('KH001', N'Nguyễn Văn A', '0901234567', 120),
('KH002', N'Trần Thị B', '0912345678', 200),
('KH003', N'Lê Hoàng C', '0923456789', 150),
('KH004', N'Phạm Minh D', '0934567890', 300),
('KH005', N'Đỗ Thị E', '0945678901', 180),
('KH006', N'Bùi Văn F', '0956789012', 50),
('KH007', N'Ngô Thị G', '0967890123', 70),
('KH008', N'Huỳnh Minh H', '0978901234', 400),
('KH009', N'Tạ Thị I', '0989012345', 90),
('KH010', N'Võ Thành K', '0990123456', 250);
GO

-- 30 sản phẩm thật
INSERT INTO SanPham (maSP, tenSP, giaBan, loaiSP)
VALUES
('SP001', N'Gạo ST25', 25000, N'Thực phẩm'),
('SP002', N'Mì gói Hảo Hảo', 3500, N'Thực phẩm'),
('SP003', N'Nước suối Lavie 500ml', 5000, N'Đồ uống'),
('SP004', N'Coca-Cola lon 330ml', 10000, N'Đồ uống'),
('SP005', N'Bánh Oreo', 15000, N'Thực phẩm'),
('SP006', N'Sữa tươi TH True Milk', 30000, N'Đồ uống'),
('SP007', N'Bột giặt Omo 2.7kg', 120000, N'Hàng gia dụng'),
('SP008', N'Nước rửa chén Sunlight 750ml', 35000, N'Hàng gia dụng'),
('SP009', N'Dầu ăn Tường An 1L', 45000, N'Thực phẩm'),
('SP010', N'Trà xanh C2 chai 360ml', 7000, N'Đồ uống'),
('SP011', N'Bánh Chocopie', 22000, N'Thực phẩm'),
('SP012', N'Kem đánh răng Colgate', 18000, N'Hàng gia dụng'),
('SP013', N'Khăn giấy Bless You', 25000, N'Hàng gia dụng'),
('SP014', N'Nước giặt Ariel 3.5kg', 165000, N'Hàng gia dụng'),
('SP015', N'Mì Omachi', 5000, N'Thực phẩm'),
('SP016', N'Sữa đậu nành Fami', 12000, N'Đồ uống'),
('SP017', N'Cà phê G7', 40000, N'Đồ uống'),
('SP018', N'Bánh mì sandwich', 18000, N'Thực phẩm'),
('SP019', N'Trà sữa TEA+, 350ml', 9000, N'Đồ uống'),
('SP020', N'Nước tăng lực Redbull', 12000, N'Đồ uống'),
('SP021', N'Chảo chống dính Sunhouse', 250000, N'Hàng gia dụng'),
('SP022', N'Nước mắm Nam Ngư 500ml', 35000, N'Thực phẩm'),
('SP023', N'Muối i-ốt 500g', 7000, N'Thực phẩm'),
('SP024', N'Dầu gội Clear 650g', 115000, N'Hàng gia dụng'),
('SP025', N'Thùng mì Gấu Đỏ', 95000, N'Thực phẩm'),
('SP026', N'Bia Heineken lon', 23000, N'Đồ uống'),
('SP027', N'Nước yến Sanest', 45000, N'Đồ uống'),
('SP028', N'Bếp điện từ Sunhouse', 1500000, N'Hàng gia dụng'),
('SP029', N'Đèn LED bàn học', 120000, N'Hàng gia dụng'),
('SP030', N'Bánh quy Cosy', 42000, N'Thực phẩm');
GO

--------------------------------------------------------------------------------

-- 16 hóa đơn: 5 cái tháng 1, 6 cái tháng 2, 5 cái tháng 3

DECLARE @hd INT = 1;
DECLARE @thang INT;
DECLARE @ngay DATE;
DECLARE @maKH VARCHAR(10);
DECLARE @maNV VARCHAR(10);
DECLARE @soCT INT;
DECLARE @iCT INT;
DECLARE @sanpham INT;
DECLARE @soLuong INT;

WHILE @hd <= 16
BEGIN
    -- Xác định tháng
    IF @hd <= 5
        SET @thang = 1;
    ELSE IF @hd <= 11
        SET @thang = 2;
    ELSE
        SET @thang = 3;

    SET @ngay = DATEFROMPARTS(2025, @thang, (ABS(CHECKSUM(NEWID())) % 28) + 1);

    SET @maKH = FORMAT((ABS(CHECKSUM(NEWID())) % 10) + 1, 'KH000');
    SET @maNV = FORMAT((ABS(CHECKSUM(NEWID())) % 5) + 1, 'NV000');

    -- Thêm hóa đơn
    INSERT INTO HoaDon (maHD, maNV, maKH, ngayLapHD)
    VALUES (FORMAT(@hd, 'HD000'), @maNV, @maKH, @ngay);

    -- Thêm 2-4 chi tiết mỗi hóa đơn
    SET @soCT = (ABS(CHECKSUM(NEWID())) % 3) + 2;
    SET @iCT = 1;

    WHILE @iCT <= @soCT
    BEGIN
        SET @sanpham = (ABS(CHECKSUM(NEWID())) % 30) + 1;
        SET @soLuong = (ABS(CHECKSUM(NEWID())) % 5) + 1;

        IF NOT EXISTS (
            SELECT 1 FROM ChiTietHoaDon
            WHERE maHD = FORMAT(@hd, 'HD000') AND maSP = FORMAT(@sanpham, 'SP000')
        )
        BEGIN
            INSERT INTO ChiTietHoaDon (maHD, maSP, soLuong)
            VALUES (FORMAT(@hd, 'HD000'), FORMAT(@sanpham, 'SP000'), @soLuong);

            SET @iCT += 1;
        END
    END

    SET @hd += 1;
END
GO

