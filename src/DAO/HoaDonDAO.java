package DAO;

import Entity.HoaDon;
import Entity.KhachHang;
import Model.KetNoiDB;
import java.sql.*;
import java.util.*;

public class HoaDonDAO {

    // ============================
    // 1. Lấy danh sách hóa đơn chờ thanh toán
    // ============================
    // Trả về danh sách hoặc 1 hóa đơn cụ thể (nếu truyền mã)
    public List<HoaDon> getHoaDonCho(Integer maHoaDon) {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon WHERE TrangThai = N'Chờ thanh toán'";

        // 👉 Nếu có mã hóa đơn cụ thể, thêm điều kiện lọc
        if (maHoaDon != null) {
            sql += " AND MaHoaDon = ?";
        }

        sql += " ORDER BY MaHoaDon ASC";

        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            if (maHoaDon != null) {
                ps.setInt(1, maHoaDon);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HoaDon hd = new HoaDon();
                    hd.setMaHoaDon(rs.getInt("MaHoaDon"));
                    hd.setMaHoaDonText(String.format("HD%d", rs.getInt("MaHoaDon")));
                    hd.setMaKhachHang(rs.getInt("MaKhachHang"));
                    hd.setTenKhachHang(rs.getString("TenKhachHang"));
                    hd.setSoDienThoai(rs.getString("SoDienThoai"));
                    hd.setSoLuong(rs.getInt("SoLuong"));
                    hd.setTongTien(rs.getInt("TongTien"));
                    hd.setNgayLap(rs.getDate("NgayLap"));
                    hd.setTrangThai(rs.getString("TrangThai"));
                    list.add(hd);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean taoHoaDonMoi() {
        String sqlInsert = "INSERT INTO HoaDon (TrangThai) VALUES (N'Chờ thanh toán')";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sqlInsert)) {

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean capNhatKhachHangChoHoaDon(int maHD, int maKH, String tenKH, String sdt) {
        String sql = "UPDATE HoaDon SET MaKhachHang = ?, TenKhachHang=?, SoDienThoai=? WHERE MaHoaDon = ?";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, maKH);
            ps.setString(2, tenKH);
            ps.setString(3, sdt);
            ps.setInt(4, maHD);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public KhachHang capNhatKhachHangChoHoaDon(int maHoaDon) {
        KhachHang kh = null;
        try {
            String sql = "SELECT k.TenKhachHang, k.SoDienThoai "
                    + "FROM HoaDon h JOIN KhachHang k ON h.MaKhachHang = k.MaKhachHang "
                    + "WHERE h.MaHoaDon = ?";
            Connection conn = KetNoiDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, maHoaDon);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                kh = new KhachHang();
                kh.setTenKhachHang(rs.getString("TenKhachHang"));
                kh.setSoDienThoai(rs.getString("SoDienThoai"));
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kh;
    }

    public boolean xoaHoaDon(int maHoaDon) {
        String sql = "DELETE FROM HoaDon WHERE MaHoaDon = ?";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, maHoaDon);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean capNhatThanhToan(int maHoaDon, int soLuong, double tongTien) {
        String sql = "UPDATE HoaDon SET SoLuong = ?, TongTien = ?, TrangThai = N'Hoàn thành' WHERE MaHoaDon = ?";
        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, soLuong);
            ps.setDouble(2, tongTien);
            ps.setInt(3, maHoaDon);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<HoaDon> getHoaDonHoanThanh() {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon WHERE TrangThai = N'Hoàn thành' ORDER BY MaHoaDon ASC";

        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(rs.getInt("MaHoaDon"));

                // ✅ Định dạng mã hóa đơn (ví dụ: HD001)
                hd.setMaHoaDonText(String.format("HD%d", rs.getInt("MaHoaDon")));

                hd.setMaKhachHang(rs.getInt("MaKhachHang"));
                hd.setTenKhachHang(rs.getString("TenKhachHang"));
                hd.setSoDienThoai(rs.getString("SoDienThoai"));
                hd.setSoLuong(rs.getInt("SoLuong"));
                hd.setTongTien(rs.getInt("TongTien"));
                hd.setNgayLap(rs.getDate("NgayLap"));
                hd.setTrangThai(rs.getString("TrangThai"));

                list.add(hd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<HoaDon> timTheoSoDienThoai(String soDienThoai) {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon WHERE SoDienThoai LIKE ? AND TrangThai = N'Hoàn thành'";

        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + soDienThoai + "%"); // tìm tương đối
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(rs.getInt("MaHoaDon"));
                hd.setMaHoaDonText(String.format("HD%d", rs.getInt("MaHoaDon")));
                hd.setMaKhachHang(rs.getInt("MaKhachHang"));
                hd.setTenKhachHang(rs.getString("TenKhachHang"));
                hd.setSoDienThoai(rs.getString("SoDienThoai"));
                hd.setSoLuong(rs.getInt("SoLuong"));
                hd.setTongTien(rs.getInt("TongTien"));
                hd.setNgayLap(rs.getDate("NgayLap"));
                hd.setTrangThai(rs.getString("TrangThai"));
                list.add(hd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<HoaDon> layHoaDonTheoKhoangNgay(java.util.Date tuNgay, java.util.Date denNgay) {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon WHERE NgayLap >= ? AND NgayLap < DATEADD(DAY, 1, ?) AND TrangThai = N'Hoàn thành'";

        try (Connection con = KetNoiDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(tuNgay.getTime()));
            ps.setDate(2, new java.sql.Date(denNgay.getTime()));

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(rs.getInt("MaHoaDon"));
                hd.setTenKhachHang(rs.getString("TenKhachHang"));
                hd.setSoDienThoai(rs.getString("SoDienThoai"));
                hd.setSoLuong(rs.getInt("SoLuong"));
                hd.setTongTien(rs.getInt("TongTien"));
                hd.setNgayLap(rs.getDate("NgayLap"));
                hd.setTrangThai(rs.getString("TrangThai"));
                list.add(hd);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
