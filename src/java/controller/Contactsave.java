package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Contact;

public class Contactsave {

    public static int save(Contact obj) {
        int i = 0;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into messages(name,email,message)values(?,?,?)");
            ps.setString(1, obj.getName());
            ps.setString(2, obj.getEmail());
            ps.setString(3, obj.getMessage());
            i = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }
    public static List<Contact> read() {
        List<Contact> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from messages");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Contact b = new Contact();
                b.setId(rs.getInt(1));
                b.setName(rs.getString(2));
                b.setEmail(rs.getString(3));
                b.setMessage(rs.getString(4));
                b.setCreatedAt(rs.getTimestamp(5));
                list.add(b);
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
