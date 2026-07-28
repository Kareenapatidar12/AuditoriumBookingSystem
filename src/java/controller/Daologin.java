package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Beanlogin;

public class Daologin {
//insert data login table

    public static int save(Beanlogin obj) {

        int i = 0;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into login(name,email,password,number)values(?,?,?,?)");
            ps.setString(1, obj.getName());
            ps.setString(2, obj.getEmail());
            ps.setString(3, obj.getPassword());
            ps.setString(4, obj.getNumber());
            i = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }

    // 🔹 Read all users
    public static List<Beanlogin> read() {
        List<Beanlogin> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from login");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Beanlogin b = new Beanlogin();
                b.setId(rs.getInt("id"));
                b.setName(rs.getString("name"));
                b.setEmail(rs.getString("email"));
                b.setPassword(rs.getString("password"));
                b.setNumber(rs.getString("number"));
                list.add(b);
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 🔍 Search user by name 
    public static List<Beanlogin> search(String name) {
        List<Beanlogin> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from login where name like ?");
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Beanlogin b = new Beanlogin();
                b.setId(rs.getInt("id"));
                b.setName(rs.getString("name"));
                b.setEmail(rs.getString("email"));
                b.setPassword(rs.getString("password"));
                b.setNumber(rs.getString("number"));
                list.add(b);
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
//delete user login information

    public static int delete(int id) {
        int i = 0;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("delete from login where id=?");
            ps.setInt(1, id);
            i = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }
// edit user information

    public static Beanlogin edit(int id) {
        Beanlogin o = new Beanlogin();
        try {
                       Connection con = DBConnection.getConnection();
            PreparedStatement psmt = con.prepareStatement("select *from login where id=?");
            psmt.setInt(1, id);
            ResultSet rs = psmt.executeQuery();
            while (rs.next()) {
                o.setId(rs.getInt(1));
                o.setName(rs.getString(2));
                o.setEmail(rs.getString(3));
                o.setPassword(rs.getString(4));
                o.setNumber(rs.getString(5));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return o;
    }
//update user information

    public static int update(Beanlogin ob) {
        int i = 0;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement psmt = con.prepareStatement("UPDATE login SET name=?, email=?, password=?, number=? WHERE id=?");
            psmt.setString(1, ob.getName());
            psmt.setString(2, ob.getEmail());
            psmt.setString(3, ob.getPassword());
            psmt.setString(4, ob.getNumber());
            psmt.setInt(5, ob.getId());
            i = psmt.executeUpdate();
            psmt.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return i;
    }
}
