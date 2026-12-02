package dao;

import model.GiangVien;
import util.DBConnect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GiangVienDAO {

    public List<GiangVien> getAll() {
        List<GiangVien> list = new ArrayList<>();
        String sql = "SELECT * FROM GiangVien";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean insert(GiangVien gv) {
        String sql = "INSERT INTO GiangVien (MaGV, HoDem, Ten, GioiTinh, NgaySinh, HocVi, Email, SoDienThoai, MaKhoa) VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, gv.getMaGV());
            ps.setString(2, gv.getHoDem());
            ps.setString(3, gv.getTen());
            ps.setString(4, gv.getGioiTinh());
            ps.setDate(5, gv.getNgaySinh());
            ps.setString(6, gv.getHocVi());
            ps.setString(7, gv.getEmail());
            ps.setString(8, gv.getSoDienThoai());
            ps.setString(9, gv.getMaKhoa());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public boolean update(GiangVien gv) {
        String sql = "UPDATE GiangVien SET HoDem=?, Ten=?, GioiTinh=?, NgaySinh=?, HocVi=?, Email=?, SoDienThoai=?, MaKhoa=? WHERE MaGV=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, gv.getHoDem());
            ps.setString(2, gv.getTen());
            ps.setString(3, gv.getGioiTinh());
            ps.setDate(4, gv.getNgaySinh());
            ps.setString(5, gv.getHocVi());
            ps.setString(6, gv.getEmail());
            ps.setString(7, gv.getSoDienThoai());
            ps.setString(8, gv.getMaKhoa());
            ps.setString(9, gv.getMaGV());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public boolean delete(String maGV) {
        String sql = "DELETE FROM GiangVien WHERE MaGV=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maGV);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public List<GiangVien> search(String keyword) {
        List<GiangVien> list = new ArrayList<>();
        String sql = "SELECT * FROM GiangVien WHERE MaGV LIKE ? OR (HoDem + ' ' + Ten) LIKE ? OR MaKhoa LIKE ?";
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

    private GiangVien mapRow(ResultSet rs) throws SQLException {
        return new GiangVien(
            rs.getString("MaGV"), rs.getString("HoDem"), rs.getString("Ten"),
            rs.getString("GioiTinh"), rs.getDate("NgaySinh"), rs.getString("HocVi"),
            rs.getString("Email"), rs.getString("SoDienThoai"), rs.getString("MaKhoa")
        );
    }
}