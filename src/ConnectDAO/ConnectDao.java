package ConnectDAO;

import java.sql.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author ADMIN
 */
public class ConnectDao {

    public Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Thiết lập driver thành công .");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Assignment", "root", "123456");
            if (con != null) {
                System.out.println("Kết nối thành công .");
            } else {
                System.out.println("Kết nối không thành công .");
            }
            return con;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void main(String[] args) {
        ConnectDao con = new ConnectDao();
        if (con.getConnection() == null) {
            System.out.println("Kết nối không thành công");
        } else {
            System.out.println("Kết nối thành công ");
        }
    }
}
