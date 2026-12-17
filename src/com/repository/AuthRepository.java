package com.repository;

import com.entity.Learner;
import com.enums.Role;
import com.exception.InvalidCredentialException;
import com.utility.DbConnection;

import java.sql.*;

public class AuthRepository {

    public Role login(String username, String password)
    {
        try(Connection conn = DbConnection.DbConnect()){


            String sql = "{CALL login(?,?,?)}";

            CallableStatement callableStatement = conn.prepareCall(sql);

            callableStatement.setString(1,username);

            callableStatement.setString(2,password);
            callableStatement.registerOutParameter(3, Types.VARCHAR);


            callableStatement.execute();


            String role = callableStatement.getString(3);

            return Role.valueOf(role);

        } catch (SQLException e) {
            throw new InvalidCredentialException("Invalid Credentials");
        }
    }

    public void signup(Learner learner) throws SQLException {
        Connection conn = DbConnection.DbConnect();
        try{
            conn.setAutoCommit(false);

            String sql ="insert into user(username,password,role,is_active) values (?,?,?,?)";
            PreparedStatement preparedStatement = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1,learner.getUser().getUsername());
            preparedStatement.setString(2,learner.getUser().getPassword());
            preparedStatement.setString(3, String.valueOf(Role.LEARNER));
            preparedStatement.setBoolean(4,true);
            preparedStatement.executeUpdate();
            ResultSet rs = preparedStatement.getGeneratedKeys();
            rs.next();
            int userId = rs.getInt(1);

            sql = "insert into contact(main_email,primary_contact) values(?,?)";
            preparedStatement = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1,learner.getContact().getPrimaryEmail());
            preparedStatement.setString(2,learner.getContact().getPrimaryNumber());
            preparedStatement.executeUpdate();
            rs = preparedStatement.getGeneratedKeys();
            rs.next();
            int contactId = rs.getInt(1);

            sql = "insert into learner(name,user_id,contact_id) value (?,?,?)";
            preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1,learner.getName());
            preparedStatement.setInt(2,userId);
            preparedStatement.setInt(3,contactId);
            preparedStatement.executeUpdate();
            conn.commit();
        }catch (SQLException e)
        {
            conn.rollback();
            throw  new SQLException(e.getMessage());
        }
    }
}
