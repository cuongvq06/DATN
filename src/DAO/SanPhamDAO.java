/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Entity.SanPham;
import Model.KetNoiDB;

/**
 *
 * @author admin
 */
public class SanPhamDAO {

    public List<SanPham> getAll() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT MaSanPham, TenSanPham, TheLoai, DonGia FROM SanPham";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SanPham sp = new SanPham(
                        rs.getInt("MaSanPham"), // Mã sản phẩm
                        rs.getString("TenSanPham"),
                        rs.getString("TheLoai"),
                        rs.getInt("DonGia")
                );
                list.add(sp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Thêm sản phẩm
    public boolean insert(SanPham sp) {
        String sql = "INSERT INTO SanPham (TenSanPham, TheLoai, DonGia) VALUES (?, ?, ?)";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, sp.getTenSanPham());
            ps.setString(2, sp.getTheLoai());
            ps.setInt(3, sp.getDonGia());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Cập nhật sản phẩm
    public boolean update(SanPham sp) {
        String sql = "UPDATE SanPham SET TenSanPham = ?, TheLoai = ?, DonGia = ? WHERE MaSanPham = ?";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, sp.getTenSanPham());
            ps.setString(2, sp.getTheLoai());
            ps.setInt(3, sp.getDonGia());
            ps.setInt(4, sp.getMaSanPham());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa sản phẩm
    public boolean delete(int maSanPham) {
        String sql = "DELETE FROM SanPham WHERE MaSanPham = ?";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, maSanPham);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Tìm sản phẩm theo tên
    public List<SanPham> findByName(String keyword) {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE TenSanPham LIKE ?";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                SanPham sp = new SanPham(
                        rs.getInt("MaSanPham"),
                        rs.getString("TenSanPham"),
                        rs.getString("TheLoai"),
                        rs.getInt("DonGia")
                );
                list.add(sp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public String getMaSPTheoTen(String tenSP) {
        String sql = "SELECT MaSP FROM SanPham WHERE TenSP = ?";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tenSP);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("MaSP");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // nếu không tìm thấy
    }

}
