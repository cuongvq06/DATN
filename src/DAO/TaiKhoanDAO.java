/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.TaiKhoan;
import Model.KetNoiDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 */
public class TaiKhoanDAO {

    public boolean insert(TaiKhoan tk) {
        String sql = "INSERT INTO TaiKhoan (HoTen, SoDienThoai, VaiTro, TenDangNhap, MatKhau, TrangThai) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = KetNoiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tk.getHoTen());
            ps.setString(2, tk.getSoDienThoai());
            ps.setString(3, tk.getVaiTro());
            ps.setString(4, tk.getTenDangNhap());
            ps.setString(5, tk.getMatKhau());
            ps.setString(6, tk.getTrangThai());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Cập nhật tài khoản
    public boolean update(TaiKhoan tk) {
        String sql = "UPDATE TaiKhoan SET HoTen=?, SoDienThoai=?, VaiTro=?, MatKhau=?, TrangThai=? WHERE MaTaiKhoan=?";
        try (Connection conn = KetNoiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tk.getHoTen());
            ps.setString(2, tk.getSoDienThoai());
            ps.setString(3, tk.getVaiTro());
            ps.setString(4, tk.getMatKhau());
            ps.setString(5, tk.getTrangThai());
            ps.setInt(6, tk.getMaTaiKhoan());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Xóa tài khoản
    public boolean delete(int maTaiKhoan) {
        String sql = "DELETE FROM TaiKhoan WHERE MaTaiKhoan=?";
        try (Connection conn = KetNoiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maTaiKhoan);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lấy toàn bộ danh sách tài khoản
    public List<TaiKhoan> getAll() {
        List<TaiKhoan> list = new ArrayList<>();
        String sql = "SELECT * FROM TaiKhoan";
        try (Connection conn = KetNoiDB.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                TaiKhoan tk = new TaiKhoan(
                        rs.getInt("MaTaiKhoan"),
                        rs.getString("HoTen"),
                        rs.getString("SoDienThoai"),
                        rs.getString("VaiTro"),
                        rs.getString("TenDangNhap"),
                        rs.getString("MatKhau"),
                        rs.getString("TrangThai")
                );
                list.add(tk);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Tìm theo tên đăng nhập (dùng cho đăng nhập)
    // Trả về TaiKhoan nếu username + password khớp, ngược lại trả null
    public TaiKhoan findByUsername(String username, String password) {
        String sql = "SELECT * FROM TaiKhoan WHERE TenDangNhap = ? AND MatKhau = ?";
        try (Connection conn = KetNoiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new TaiKhoan(
                        rs.getInt("MaTaiKhoan"),
                        rs.getString("HoTen"),
                        rs.getString("SoDienThoai"),
                        rs.getString("VaiTro"),
                        rs.getString("TenDangNhap"),
                        rs.getString("MatKhau"),
                        rs.getString("TrangThai")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean capNhatTrangThai(int maTaiKhoan, String trangThai) {
        String sql = "UPDATE TaiKhoan SET TrangThai = ? WHERE MaTaiKhoan = ?";
        try (Connection conn = KetNoiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trangThai); // nhớ dùng đúng chuỗi: "Hoạt động" hoặc "Không hoạt động"
            ps.setInt(2, maTaiKhoan);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean doiMatKhau(int maTaiKhoan, String matKhauMoi) {
        String sql = "UPDATE TaiKhoan SET MatKhau = ? WHERE MaTaiKhoan = ?";
        try (Connection conn = KetNoiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, matKhauMoi);
            ps.setInt(2, maTaiKhoan);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
