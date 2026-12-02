-- 1. Tạo cơ sở dữ liệu
CREATE DATABASE QL_SinhVien_GiangVien;
GO

USE QL_SinhVien_GiangVien;
GO

-- 2. Tạo bảng Khoa
CREATE TABLE Khoa (
    MaKhoa VARCHAR(10) PRIMARY KEY,
    TenKhoa NVARCHAR(100) NOT NULL UNIQUE,
    SoDienThoai VARCHAR(15)
);
GO

-- 3. Tạo bảng GiangVien
CREATE TABLE GiangVien (
    MaGV VARCHAR(10) PRIMARY KEY,
    HoDem NVARCHAR(50) NOT NULL,
    Ten NVARCHAR(20) NOT NULL,
    GioiTinh NVARCHAR(10) NOT NULL CHECK (GioiTinh IN (N'Nam', N'Nữ', N'Khác')),
    NgaySinh DATE NOT NULL,
    HocVi NVARCHAR(50) DEFAULT N'Thạc sĩ',
    Email VARCHAR(100) UNIQUE,
    SoDienThoai VARCHAR(15),
    MaKhoa VARCHAR(10) NOT NULL,
    CONSTRAINT FK_GiangVien_Khoa FOREIGN KEY (MaKhoa) REFERENCES Khoa(MaKhoa)
);
GO

-- 4. Tạo bảng Lop
CREATE TABLE Lop (
    MaLop VARCHAR(15) PRIMARY KEY,
    TenLop NVARCHAR(100) NOT NULL,
    KhoaHoc VARCHAR(20) NOT NULL,
    MaKhoa VARCHAR(10) NOT NULL,
    MaGVCN VARCHAR(10) NULL,
    CONSTRAINT FK_Lop_Khoa FOREIGN KEY (MaKhoa) REFERENCES Khoa(MaKhoa),
    CONSTRAINT FK_Lop_GiangVien FOREIGN KEY (MaGVCN) REFERENCES GiangVien(MaGV)
);
GO

-- 5. Tạo bảng SinhVien
CREATE TABLE SinhVien (
    MaSV VARCHAR(15) PRIMARY KEY,
    HoDem NVARCHAR(50) NOT NULL,
    Ten NVARCHAR(20) NOT NULL,
    GioiTinh NVARCHAR(10) NOT NULL CHECK (GioiTinh IN (N'Nam', N'Nữ', N'Khác')),
    NgaySinh DATE NOT NULL,
    DiaChi NVARCHAR(200),
    Email VARCHAR(100) UNIQUE,
    SoDienThoai VARCHAR(15),
    MaLop VARCHAR(15) NOT NULL,
    CONSTRAINT FK_SinhVien_Lop FOREIGN KEY (MaLop) REFERENCES Lop(MaLop)
);
GO

-- 6. Tạo bảng MonHoc
CREATE TABLE MonHoc (
    MaMH VARCHAR(10) PRIMARY KEY,
    TenMH NVARCHAR(100) NOT NULL,
    SoTinChi INT NOT NULL CHECK (SoTinChi > 0 AND SoTinChi <= 10),
    MaKhoa VARCHAR(10) NOT NULL,
    CONSTRAINT FK_MonHoc_Khoa FOREIGN KEY (MaKhoa) REFERENCES Khoa(MaKhoa)
);
GO

-- 7. Tạo bảng BangDiem
CREATE TABLE BangDiem (
    MaSV VARCHAR(15) NOT NULL,
    MaMH VARCHAR(10) NOT NULL,
    HocKy INT NOT NULL CHECK (HocKy IN (1, 2, 3)),
    NamHoc VARCHAR(15) NOT NULL,
    MaGV VARCHAR(10) NOT NULL,
    DiemChuyenCan DECIMAL(4,2) DEFAULT 0 CHECK (DiemChuyenCan >= 0 AND DiemChuyenCan <= 10),
    DiemGiuaKy DECIMAL(4,2) DEFAULT 0 CHECK (DiemGiuaKy >= 0 AND DiemGiuaKy <= 10),
    DiemCuoiKy DECIMAL(4,2) DEFAULT 0 CHECK (DiemCuoiKy >= 0 AND DiemCuoiKy <= 10),
    DiemTongKet AS CAST(ROUND(DiemChuyenCan * 0.1 + DiemGiuaKy * 0.3 + DiemCuoiKy * 0.6, 2) AS DECIMAL(4,2)) PERSISTED,
    CONSTRAINT PK_BangDiem PRIMARY KEY (MaSV, MaMH, HocKy, NamHoc),
    CONSTRAINT FK_BangDiem_SinhVien FOREIGN KEY (MaSV) REFERENCES SinhVien(MaSV),
    CONSTRAINT FK_BangDiem_MonHoc FOREIGN KEY (MaMH) REFERENCES MonHoc(MaMH),
    CONSTRAINT FK_BangDiem_GiangVien FOREIGN KEY (MaGV) REFERENCES GiangVien(MaGV)
);
GO

-- 8. Thêm dữ liệu mẫu để kiểm thử
INSERT INTO Khoa (MaKhoa, TenKhoa, SoDienThoai) VALUES
('CNTT', N'Công nghệ thông tin', '02436336507'),
('QTKD', N'Quản trị kinh doanh', '02436336508'),
('KT',   N'Kế toán',             '02436336509');

INSERT INTO GiangVien (MaGV, HoDem, Ten, GioiTinh, NgaySinh, HocVi, Email, SoDienThoai, MaKhoa) VALUES
('GV001', N'Nguyễn Văn', N'An',    N'Nam', '1982-05-14', N'Tiến sĩ', 'an.nv@university.edu.vn',   '0912345601', 'CNTT'),
('GV002', N'Trần Thị',   N'Bình',  N'Nữ',  '1988-09-20', N'Thạc sĩ', 'binh.tt@university.edu.vn', '0912345602', 'CNTT'),
('GV003', N'Lê Hoàng',   N'Cường', N'Nam', '1985-03-10', N'Thạc sĩ', 'cuong.lh@university.edu.vn','0912345603', 'QTKD');

INSERT INTO Lop (MaLop, TenLop, KhoaHoc, MaKhoa, MaGVCN) VALUES
('TH29.01', N'Tin học 29.01', '2025-2029', 'CNTT', 'GV001'),
('TH29.02', N'Tin học 29.02', '2025-2029', 'CNTT', 'GV002'),
('QT29.01', N'Quản trị 29.01','2025-2029', 'QTKD', 'GV003');

INSERT INTO SinhVien (MaSV, HoDem, Ten, GioiTinh, NgaySinh, DiaChi, Email, SoDienThoai, MaLop) VALUES
('SV25001', N'Phạm Minh',  N'Đức',  N'Nam', '2007-04-12', N'Hà Nội',   'duc.pm@student.edu.vn',   '0981112201', 'TH29.01'),
('SV25002', N'Nguyễn Thu', N'Hà',   N'Nữ',  '2007-08-25', N'Bắc Ninh', 'ha.nt@student.edu.vn',    '0981112202', 'TH29.01'),
('SV25003', N'Đỗ Quang',   N'Huy',  N'Nam', '2007-11-03', N'Hải Phòng','huy.dq@student.edu.vn',   '0981112203', 'TH29.02');

INSERT INTO MonHoc (MaMH, TenMH, SoTinChi, MaKhoa) VALUES
('JAVA01', N'Lập trình Java cơ bản', 3, 'CNTT'),
('CSDL01', N'Hệ quản trị cơ sở dữ liệu SQL Server', 3, 'CNTT'),
('KTVM01', N'Kinh tế vi mô', 2, 'QTKD');

INSERT INTO BangDiem (MaSV, MaMH, HocKy, NamHoc, MaGV, DiemChuyenCan, DiemGiuaKy, DiemCuoiKy) VALUES
('SV25001', 'JAVA01', 1, '2025-2026', 'GV001', 9.0, 8.5, 8.0),
('SV25001', 'CSDL01', 1, '2025-2026', 'GV002', 8.5, 7.5, 9.0),
('SV25002', 'JAVA01', 1, '2025-2026', 'GV001', 10.0, 9.0, 9.5),
('SV25003', 'CSDL01', 1, '2025-2026', 'GV002', 8.0, 7.0, 7.5);
GO

-- 9. Truy vấn kiểm tra kết quả tổng hợp
SELECT 
    sv.MaSV,
    sv.HoDem + N' ' + sv.Ten AS HoTenSV,
    l.TenLop,
    mh.TenMH,
    gv.HoDem + N' ' + gv.Ten AS GiangVienDay,
    bd.DiemChuyenCan,
    bd.DiemGiuaKy,
    bd.DiemCuoiKy,
    bd.DiemTongKet
FROM BangDiem bd
JOIN SinhVien sv ON bd.MaSV = sv.MaSV
JOIN Lop l ON sv.MaLop = l.MaLop
JOIN MonHoc mh ON bd.MaMH = mh.MaMH
JOIN GiangVien gv ON bd.MaGV = gv.MaGV;