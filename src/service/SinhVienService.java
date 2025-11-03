/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import ConnectDAO.ConnectDao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.SinhVien;

/**
 *
 * @author ADMIN
 */

public class SinhVienService {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    public static void main(String[] args) {
        SinhVienService sv = new SinhVienService();
        sv.getAllDao();
    }
    public ArrayList<SinhVien> getAllDao() {
        ArrayList<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM STUDENTS";
        try {
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new SinhVien(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getString(6), rs.getString(7)));
            }
            con.close();
            System.out.println(list);
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public String addSV(SinhVien s) {
        String sql = "INSERT INTO STUDENTS\n"
                + "VALUES (? , ? , ? , ? , ? ,? ,?)";
        try {
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement("SELECT * FROM STUDENTS WHERE MaSV=?");
            ps.setString(1, s.getMaSV().trim());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {

                return "Mã đã có trong cơ sở dữ liệu .";
            }
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, s.getMaSV());
            ps.setString(2, s.getHoTen());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getSoDT());
            ps.setBoolean(5, s.isGioiTinh());
            ps.setString(6, s.getDiaChi());
            ps.setString(7, s.getHinh());
            ps.executeUpdate();
            con.close();
            return "Thêm thành công";
        } catch (Exception e) {
            e.printStackTrace();
            return "Thêm không thành công";
        }
        
    }

    public String deleteSV(String ma) {
        String sql = "DELETE FROM STUDENTS WHERE MaSV=?";
        try {
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, ma);
            ps.executeUpdate();
            con.close();
            return "Xóa thành công";
        } catch (Exception e) {
            e.printStackTrace();
            return "Xóa không thành công .";
        }
        
    }

    public String updateSV(SinhVien s) {
        String sql = "UPDATE STUDENTS SET HoTen=? , Email=? , SoDT=? , GioiTinh=?, DiaChi=? , Hinh=? WHERE MaSV=?";

        try {
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, s.getHoTen());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getSoDT());
            ps.setBoolean(4, s.isGioiTinh());
            ps.setString(5, s.getDiaChi());
            ps.setString(6, s.getHinh());
            ps.setString(7, s.getMaSV());
            ps.executeUpdate();
            con.close();
            return "Chỉnh sửa thành công";
        } catch (Exception e) {
            e.printStackTrace();
            return "Chỉnh sửa không thành công .";   
        }
    }
}
