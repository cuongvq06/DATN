/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import Entity.TaiKhoan;

/**
 *
 * @author admin
 */
public class Session {
    private static TaiKhoan taiKhoanDangNhap;

    public static TaiKhoan getTaiKhoanDangNhap() {
        return taiKhoanDangNhap;
    }

    public static void setTaiKhoanDangNhap(TaiKhoan tk) {
        taiKhoanDangNhap = tk;
    }

    public static void clear() {
        taiKhoanDangNhap = null;
    }
}
