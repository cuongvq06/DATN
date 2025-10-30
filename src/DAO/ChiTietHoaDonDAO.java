/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entity.ChiTietHoaDon;
import Model.KetNoiDB;
import java.sql.*;
import java.util.*;

/**
 *
 * @author admin
 */
public class ChiTietHoaDonDAO {

    public boolean themChiTietHoaDon(ChiTietHoaDon cthd) {
        String sqlCheck = "SELECT SoLuong FROM ChiTietHoaDon WHERE MaHoaDon = ? AND MaSanPham = ?";
        try (Connection conn = KetNoiDB.getConnection(); PreparedStatement psCheck = conn.prepareStatement(sqlCheck)) {

            psCheck.setInt(1, cthd.getMaHoaDon());
            psCheck.setInt(2, cthd.getMaSanPham());
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                // ✅ Đã tồn tại → cộng dồn số lượng
                int soLuongCu = rs.getInt("SoLuong");
                int soLuongMoi = soLuongCu + cthd.getSoLuong();

                String sqlUpdate = """
                UPDATE ChiTietHoaDon 
                SET SoLuong = ? 
                WHERE MaHoaDon = ? AND MaSanPham = ?
            """;

                try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate)) {
                    psUpdate.setInt(1, soLuongMoi);
                    psUpdate.setInt(2, cthd.getMaHoaDon());
                    psUpdate.setInt(3, cthd.getMaSanPham());
                    psUpdate.executeUpdate();
                }

            } else {
                // ✅ Chưa có → thêm mới (bỏ cột ThanhTien)
                String sqlInsert = """
                INSERT INTO ChiTietHoaDon (MaHoaDon, MaSanPham, TenSanPham, TheLoai, DonGia, SoLuong)
                VALUES (?, ?, ?, ?, ?, ?)
            """;

                try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {
                    psInsert.setInt(1, cthd.getMaHoaDon());
                    psInsert.setInt(2, cthd.getMaSanPham());
                    psInsert.setString(3, cthd.getTenSanPham());
                    psInsert.setString(4, cthd.getTheLoai());
                    psInsert.setInt(5, cthd.getDonGia());
                    psInsert.setInt(6, cthd.getSoLuong());
                    psInsert.executeUpdate();
                }
            }

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean xoaChiTietHoaDon(int maHoaDon, int maSanPham) {
        String sql = "DELETE FROM ChiTietHoaDon WHERE MaHoaDon = ? AND MaSanPham = ?";
        try (Connection conn = KetNoiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maHoaDon);
            ps.setInt(2, maSanPham);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0; // ✅ true nếu có dòng bị xóa

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean xoaChiTietTheoHoaDon(int maHoaDon) {
        String sql = "DELETE FROM ChiTietHoaDon WHERE MaHoaDon = ?";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, maHoaDon);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<ChiTietHoaDon> layChiTietHoaDonBoiMaHD(int maHoaDon) {
        List<ChiTietHoaDon> list = new ArrayList<>();
        String sql = """
            SELECT cthd.MaChiTiet, cthd.MaHoaDon, cthd.MaSanPham, cthd.TenSanPham, 
                   cthd.TheLoai, cthd.DonGia, cthd.SoLuong
            FROM ChiTietHoaDon cthd
            WHERE cthd.MaHoaDon = ?
        """;

        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, maHoaDon);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ChiTietHoaDon ct = new ChiTietHoaDon();
                ct.setMaChiTiet(rs.getInt("MaChiTiet"));
                ct.setMaHoaDon(rs.getInt("MaHoaDon"));
                ct.setMaSanPham(rs.getInt("MaSanPham"));
                ct.setTenSanPham(rs.getString("TenSanPham"));
                ct.setTheLoai(rs.getString("TheLoai"));
                ct.setDonGia(rs.getInt("DonGia"));
                ct.setSoLuong(rs.getInt("SoLuong"));

                list.add(ct);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean sanPhamDangDuocSuDung(int maSanPham) {
        String sql = """
        SELECT COUNT(*) FROM ChiTietHoaDon cthd
        JOIN HoaDon hd ON cthd.MaHoaDon = hd.MaHoaDon
        WHERE cthd.MaSanPham = ? AND hd.TrangThai = N'Chờ thanh toán'
    """;
        try (Connection conn = KetNoiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maSanPham);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
