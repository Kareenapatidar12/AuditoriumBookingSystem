package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Beanbooking;

public class Daobooking {
//check booking is allow or not
    public static int check(Beanbooking ob) {
        int i = 0;
        try {
            Connection conn = DBConnection.getConnection();
            String checkQuery = "SELECT COUNT(*) FROM bookings WHERE date=? AND time_slot=?";
            PreparedStatement pst = conn.prepareStatement(checkQuery);
            pst.setString(1, ob.getDate());
            pst.setString(2, ob.getTimeSlot());
            ResultSet rs = pst.executeQuery();
// past date not allowed
            if (ob.getDate().compareTo(java.time.LocalDate.now().toString()) < 0) {
                return -1;
            }
            if (rs.next()) {
                i = rs.getInt(1); // ✅ update i with the count
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }
// insert data  in table bookings

    public static int insert(Beanbooking obj) throws SQLException, ClassNotFoundException {
        int i = 0;
        Connection conn = DBConnection.getConnection();
        String insertQuery = "INSERT INTO bookings (name, email, phone, event_name, date, time_slot, amount,status) VALUES (?, ?, ?, ?, ?, ?, ?,?)";
        PreparedStatement pst = conn.prepareStatement(insertQuery);
        pst.setString(1, obj.getName());
        pst.setString(2, obj.getEmail());
        pst.setString(3, obj.getPhone());
        pst.setString(4, obj.getEventName());
        pst.setString(5, obj.getDate());
        pst.setString(6, obj.getTimeSlot());
        pst.setDouble(7, obj.getAmount());
        pst.setString(8, "Pending");
        i = pst.executeUpdate();
        conn.close();
        return i;
    }
// read the data i table form

    public static List<Beanbooking> getAllBookings() {
        List<Beanbooking> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM bookings");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Beanbooking b = new Beanbooking();
                b.setId(rs.getInt("id"));
                b.setName(rs.getString("name"));
                b.setEmail(rs.getString("email"));
                b.setPhone(rs.getString("phone"));
                b.setEventName(rs.getString("event_name"));
                b.setDate(rs.getString("date"));
                b.setTimeSlot(rs.getString("time_slot"));
                b.setAmount(rs.getDouble("amount"));
                b.setStatus(rs.getString("status"));
                list.add(b);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static int updateStatus(int id, String status) {
        int i = 0;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("UPDATE bookings SET status=? WHERE id=?");
            ps.setString(1, status);
            ps.setInt(2, id);
            i = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }
// Get bookings of logged-in user by email
    public static List<Beanbooking> getBookingsByEmail(String email) {
        List<Beanbooking> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM bookings " + "WHERE email=? " + "ORDER BY id DESC";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Beanbooking b = new Beanbooking();
                b.setId(rs.getInt("id"));
                b.setName(rs.getString("name"));
                b.setEmail(rs.getString("email"));
                b.setPhone(rs.getString("phone"));
                b.setEventName(rs.getString("event_name"));
                b.setDate(rs.getString("date"));
                b.setTimeSlot(rs.getString("time_slot"));
                b.setAmount(rs.getDouble("amount"));
                b.setStatus(rs.getString("status"));
                list.add(b);
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
public static List<Beanbooking> myBooking(String email) {

    List<Beanbooking> list = new ArrayList<>();

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM bookings WHERE email=? ORDER BY id DESC");

        ps.setString(1, email);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Beanbooking b = new Beanbooking();

            b.setId(rs.getInt("id"));
            b.setEventName(rs.getString("event_name"));
            b.setDate(rs.getString("date"));
            b.setTimeSlot(rs.getString("time_slot"));
            b.setAmount(rs.getDouble("amount"));
            b.setStatus(rs.getString("status"));

            list.add(b);
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
}