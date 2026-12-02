package dao;

import model.SinhVien;
import util.DBConnect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAO {

    public List<SinhVien> getAll() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(SinhVien sv) {
        String sql = "INSERT INTO SinhVien (MaSV, HoDem, Ten, GioiTinh, NgaySinh, DiaChi, Email, SoDienThoai, MaLop) VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getMaSV());
            ps.setString(2, sv.getHoDem());
            ps.setString(3, sv.getTen());
            ps.setString(4, sv.getGioiTinh());
            ps.setDate(5, sv.getNgaySinh());
            ps.setString(6, sv.getDiaChi());
            ps.setString(7, sv.getEmail());
            ps.setString(8, sv.getSoDienThoai());
            ps.setString(9, sv.getMaLop());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public boolean update(SinhVien sv) {
        String sql = "UPDATE SinhVien SET HoDem=?, Ten=?, GioiTinh=?, NgaySinh=?, DiaChi=?, Email=?, SoDienThoai=?, MaLop=? WHERE MaSV=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getHoDem());
            ps.setString(2, sv.getTen());
            ps.setString(3, sv.getGioiTinh());
            ps.setDate(4, sv.getNgaySinh());
            ps.setString(5, sv.getDiaChi());
            ps.setString(6, sv.getEmail());
            ps.setString(7, sv.getSoDienThoai());
            ps.setString(8, sv.getMaLop());
            ps.setString(9, sv.getMaSV());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public boolean delete(String maSV) {
        String sql = "DELETE FROM SinhVien WHERE MaSV=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public List<SinhVien> search(String keyword) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien WHERE MaSV LIKE ? OR (HoDem + ' ' + Ten) LIKE ? OR MaLop LIKE ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    private SinhVien mapRow(ResultSet rs) throws SQLException {
        return new SinhVien(
            rs.getString("MaSV"), rs.getString("HoDem"), rs.getString("Ten"),
            rs.getString("GioiTinh"), rs.getDate("NgaySinh"), rs.getString("DiaChi"),
            rs.getString("Email"), rs.getString("SoDienThoai"), rs.getString("MaLop")
        );
    }
}