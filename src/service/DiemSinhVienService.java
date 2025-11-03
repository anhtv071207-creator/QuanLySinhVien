/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import ConnectDAO.ConnectDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Diem;
import model.SinhVien;

/**
 *
 * @author ADMIN
 */
public class DiemSinhVienService {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public ArrayList<Diem> getAll() {

        String sql = "SELECT G.Id, ST.MaSV ,ST.HoTen , G.TiengAnh , G.TinHoc , G.GDTC , CAST(CAST(SUM(G.TiengAnh + G.TinHoc + G.GDTC) AS FLOAT)/3 AS DECiMAL(5,2))\n"
                + "FROM GRADE AS G JOIN STUDENTS AS ST ON G.MaSV = ST.MaSV\n"
                + "GROUP BY G.Id,ST.MaSV ,ST.HoTen , G.TiengAnh , G.TinHoc , G.GDTC\n";
        ArrayList<Diem> list = new ArrayList<>();
        try {
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Diem(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getFloat(4), rs.getFloat(5), rs.getFloat(6), rs.getFloat(7)));
            }
            con.close();
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public ArrayList<Diem> getTop3() {
        String sql = "SELECT TOP 3 G.Id, ST.MaSV ,ST.HoTen , G.TiengAnh , G.TinHoc , G.GDTC , CAST(CAST(SUM(G.TiengAnh + G.TinHoc + G.GDTC) AS FLOAT)/3 AS DECiMAL(5,2))\n"
                + "FROM GRADE AS G JOIN STUDENTS AS ST ON G.MaSV = ST.MaSV\n"
                + "GROUP BY G.Id,ST.MaSV ,ST.HoTen , G.TiengAnh , G.TinHoc , G.GDTC\n"
                + "ORDER BY SUM(G.TiengAnh + G.TinHoc + G.GDTC)/3 DESC";
        ArrayList<Diem> list = new ArrayList<>();
        try {
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Diem(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getFloat(4), rs.getFloat(5), rs.getFloat(6), rs.getFloat(7)));
            }
            con.close();
            return list;
        } catch (Exception e) {
        }
        return null;
    }

    public int addDiem(Diem d) {
        int soDong = 0;
        String sql = "INSERT INTO GRADE(MaSV ,TiengAnh , TinHoc , GDTC)\n"
                + "VALUES (?,?,?,?)";
        try {
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, d.getMaSv());
            ps.setFloat(2, d.getTiengAnh());
            ps.setFloat(3, d.getTinHoc());
            ps.setFloat(4, d.getGDTC());
            soDong = ps.executeUpdate();
        } catch (Exception e) {
        }
        return soDong;
    }

    public int deleteDiem(String ma) {
        String sql = "DELETE FROM GRADE WHERE MaSV=?";
        int soDong = 0;
        try {
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, ma);
            soDong = ps.executeUpdate();
            return soDong;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return soDong;
    }
    
    public int updateDiem(Diem d){
        int soDong = 0 ;
        String sql = "UPDATE GRADE SET TiengAnh=?,TinHoc=?,GDTC=? WHERE MaSV=?";
        try {
            con = new ConnectDao().getConnection();
            ps = con.prepareStatement(sql);
            ps.setFloat(1, d.getTiengAnh());
            ps.setFloat(2, d.getTinHoc());
            ps.setFloat(3, d.getGDTC());
            ps.setString(4, d.getMaSv());
            soDong = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return soDong;
    }
}
