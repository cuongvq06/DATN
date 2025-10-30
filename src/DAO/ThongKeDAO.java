/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.KetNoiDB;
import java.sql.*;
import java.util.*;

/**
 *
 * @author admin
 */
public class ThongKeDAO {

    public List<Object[]> layDoanhThu(java.util.Date tuNgay, java.util.Date denNgay) {
        List<Object[]> list = new ArrayList<>();

        String sql = """
        SELECT 
            CONVERT(date, NgayLap) AS Ngay,
            COUNT(MaHoaDon) AS SoHoaDon,
            SUM(SoLuong) AS SoLuongSanPham,
            SUM(TongTien) AS DoanhThu
        FROM HoaDon
        WHERE TrangThai = N'Hoàn thành'
          AND NgayLap >= ? 
          AND NgayLap < DATEADD(day, 1, ?)
        GROUP BY CONVERT(date, NgayLap)
        ORDER BY Ngay ASC
    """;

        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(tuNgay.getTime()));
            ps.setDate(2, new java.sql.Date(denNgay.getTime()));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] row = {
                        rs.getDate("Ngay"),
                        rs.getInt("SoHoaDon"),
                        rs.getInt("SoLuongSanPham"),
                        rs.getInt("DoanhThu")
                    };
                    list.add(row);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Object[]> laySanPhamBanChay(java.util.Date tuNgay, java.util.Date denNgay) {
        List<Object[]> list = new ArrayList<>();

        String sql = """
        SELECT 
            TenSanPham,
            SUM(SoLuong) AS TongSoLuong,
            SUM(SoLuong * DonGia) AS DoanhThu
        FROM ChiTietHoaDon
        WHERE MaHoaDon IN (
            SELECT MaHoaDon 
            FROM HoaDon 
            WHERE TrangThai = N'Hoàn thành'
              AND NgayLap >= ? 
              AND NgayLap < DATEADD(day, 1, ?)
        )
        GROUP BY TenSanPham
        ORDER BY TongSoLuong DESC
    """;

        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(tuNgay.getTime()));
            ps.setDate(2, new java.sql.Date(denNgay.getTime()));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] row = {
                        rs.getString("TenSanPham"),
                        rs.getInt("TongSoLuong"),
                        rs.getInt("DoanhThu")
                    };
                    list.add(row);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
