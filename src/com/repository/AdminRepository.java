package com.repository;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.entity.Contact;
import com.entity.Course;
import com.entity.Instructor;
import com.entity.User;
import com.enums.Role;
import com.utility.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    public List<CourseDto> getAllCourseInfo()
    {
        try{
            Connection conn = DbConnection.DbConnect();
            String sql= """
                    select  c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c join instructor i on c.instructor_id = i.id
                    join departement d on c.departement_id = d.id
                    """;
            PreparedStatement psmt = conn.prepareStatement(sql);
            ResultSet rst = psmt.executeQuery();
            List<CourseDto> list = new ArrayList<>();
            while(rst.next()){
                CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getDouble("fee"),
                        rst.getString("instructor_name"),
                        rst.getString("department_name")
                );
                list.add(dto);
            }
            conn.close();
            return list;
        }
        catch (SQLException e)
        {
            IO.println(e.getMessage());
        }
        return null;
    }

    public void onBoardInstructor(Instructor instructor) throws SQLException {
        Connection conn = DbConnection.DbConnect();
        try {
            conn.setAutoCommit(false);
            String sql = "insert into contact(main_email,primary_contact) values(?,?)";
            PreparedStatement psmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            psmt.setString(1, instructor.getContact().getPrimaryEmail());
            psmt.setString(2, instructor.getContact().getPrimaryNumber());
            psmt.executeUpdate();
            ResultSet rst = psmt.getGeneratedKeys();
            rst.next();
            int contactId = rst.getInt(1);

            sql = "insert into user(username,password,role,is_active) values(?,?,?,?)";
            psmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            psmt.setString(1, instructor.getUser().getUsername());
            psmt.setString(2, instructor.getUser().getPassword());
            psmt.setString(3, String.valueOf(Role.INSTRUCTOR));
            psmt.setBoolean(4, true);
            psmt.executeUpdate();
            rst = psmt.getGeneratedKeys();
            rst.next();
            int userId = rst.getInt(1);

            sql = "insert into instructor(name,salary,contact_id,user_id) values (?,?,?,?)";
            psmt = conn.prepareStatement(sql);
            psmt.setString(1, instructor.getName());
            psmt.setDouble(2, instructor.getSalary());
            psmt.setInt(3, contactId);
            psmt.setInt(4, userId);
            psmt.executeUpdate();

            conn.commit();
            conn.close();
        } catch (SQLException e) {
            conn.rollback();

            IO.println(e.getMessage());
        }
    }
    public List<InstructorDto> getAllInstructorInfo()
    {
        Connection conn = DbConnection.DbConnect();
        try{
            String sql = """
                    select
                    i.id as 'instructor_id',
                    i.name as 'instructor_name',
                    i.salary as 'salary',
                    u.username as 'username',
                    c.main_email as 'email',
                    coalesce(a.city , 'Not Provided') as city
                    from instructor i
                    left join user u on i.user_id = u.id
                    left join contact c on i.contact_id = c.id
                    left join address a on i.address_id = a.id
                    """;
            PreparedStatement psmt = conn.prepareStatement(sql);
            ResultSet rst = psmt.executeQuery();
            List<InstructorDto> list = new ArrayList<>();
            while(rst.next())
            {
                InstructorDto dto = new InstructorDto(
                        rst.getInt("instructor_id"),
                        rst.getString("instructor_name"),
                        rst.getDouble("salary"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );
                list.add(dto);
            }
            conn.close();
            return list;

        }catch(SQLException e)
        {
            IO.println(e.getMessage());
        }
        return null;
    }
    public List<LearnerDto> getAllLearnerInfo()
    {
        Connection conn = DbConnection.DbConnect();
        try{
            String sql = """
                    select 
                        l.id as "id",
                    l.name as name,
                    u.username as username,
                    c.main_email as email,
                    coalesce(a.city , 'Not Provided') as city
                    from learner l
                    left join user u on l.user_id = u.id
                    left join address a on l.address_id = a.id
                    left join  contact c on l.contact_id = c.id
                    """;
            PreparedStatement psmt = conn.prepareStatement(sql);

            ResultSet rst = psmt.executeQuery();
            List<LearnerDto> list = new ArrayList<>();
            while(rst.next())
            {
                LearnerDto dto = new LearnerDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );
                list.add(dto);
            }
            conn.close();
            return list;
        }
        catch (SQLException e)
        {
            IO.println(e.getMessage());
        }
        return null;
    }
}
