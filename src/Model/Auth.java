/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.SQLException;
/**
 *
 * @author admin
 */
public class Auth {

    public static Connection getConnection() throws SQLException {
        return KetNoiDB.getConnection();
    }

    
}
