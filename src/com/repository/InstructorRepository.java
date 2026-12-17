package com.repository;

import com.entity.Address;
import com.entity.Contact;
import com.utility.DbConnection;

import java.sql.*;

public class InstructorRepository {
    public void updateContact(String username, Contact contact) throws SQLException {
        Connection conn = DbConnection.DbConnect();
        try{
            conn.setAutoCommit(false);
            String sql ="select i.contact_id from instructor i left join user u on u.id = i.user_id where u.username = ?";
            PreparedStatement psmt = conn.prepareStatement(sql);
            psmt.setString(1,username);
            ResultSet rst = psmt.executeQuery();
            rst.next();

            int contactId = rst.getInt(1);

            sql = "update contact set secondary_email = (?), secondary_contact =(?) where id =(?)";
            psmt = conn.prepareStatement(sql);
            psmt.setString(1, contact.getSecondaryEmail());
            psmt.setString(2,contact.getSecondaryNumber());
            psmt.setInt(3,contactId);
            psmt.executeUpdate();
            conn.commit();

        } catch (SQLException e) {
            conn.rollback();
            IO.println(e.getMessage());
        }
    }
    public void updateAddress(String username, Address address) throws SQLException {
        Connection conn = DbConnection.DbConnect();
        try{
            conn.setAutoCommit(false);
            String sql ="select i.id from instructor i left join user u on u.id = i.user_id where u.username = ?";
            PreparedStatement psmt = conn.prepareStatement(sql);
            psmt.setString(1,username);
            ResultSet rst = psmt.executeQuery();
            rst.next();
            int instructorId = rst.getInt(1);

            sql ="insert into address(city,state,pincode) values(?,?,?) ";
            psmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            psmt.setString(1, address.getCity());
            psmt.setString(2, address.getState());
            psmt.setInt(3,address.getPincode());
            psmt.executeUpdate();
            rst = psmt.getGeneratedKeys();
            rst.next();
            int addressid = rst.getInt(1);

            sql ="update instructor set address_id = ? where id = ?";
            psmt = conn.prepareStatement(sql);
            psmt.setInt(1,addressid);
            psmt.setInt(2,instructorId);
            psmt.executeUpdate();
            conn.commit();

        } catch (SQLException e) {
            conn.rollback();
            IO.println(e.getMessage());
        }
    }
}
