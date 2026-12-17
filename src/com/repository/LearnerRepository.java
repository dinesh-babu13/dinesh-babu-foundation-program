package com.repository;

import com.dto.LearnerCourseDto;
import com.entity.LearnerCourse;
import com.utility.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {
    public void enroll(String username, int courseId, LearnerCourse lc) {
        Connection conn = DbConnection.DbConnect();
        try{
            String sql = """
                    select l.id
                    from learner l
                    left join user u on l.user_id = u.id
                    where u.username = (?);
                    """;
            PreparedStatement psmt = conn.prepareStatement(sql);
            psmt.setString(1,username);
            ResultSet rst = psmt.executeQuery();
            rst.next();
            int learnerId = rst.getInt(1);

            sql ="{call enroll(?,?,?,?)}";
            psmt = conn.prepareCall(sql);
            psmt.setInt(1,learnerId);
            psmt.setInt(2,courseId);
            psmt.setDouble(3,lc.getAmount_paid());
            psmt.setString(4,lc.getCoupon());
            psmt.executeUpdate();

        }
        catch (SQLException e)
        {
            IO.println(e.getMessage());
        }
    }
    public List<LearnerCourseDto> getEnrolledCourse(String username)
    {
        Connection conn = DbConnection.DbConnect();
        try{
            String sql = """
                    select l.id
                    from learner l
                    left join user u on l.user_id = u.id
                    where u.username = (?);
                    """;
            PreparedStatement psmt = conn.prepareStatement(sql);
            psmt.setString(1,username);
            ResultSet rst = psmt.executeQuery();
            rst.next();
            int learnerId = rst.getInt(1);

            sql = """
                    select 
                        lc.course_id as 'courseId',
                        lc.amount_paid as 'amount',
                        lc.discount as 'discount',
                        lc.coupon as 'coupon',
                        lc.date_of_enrollment as 'enrolledOn'
                        from learner_has_course lc
                        where learner_id = ?
                    """;
            psmt = conn.prepareStatement(sql);
            psmt.setInt(1,learnerId);
            rst = psmt.executeQuery();
            List<LearnerCourseDto> dto = new ArrayList<>();
            while(rst.next())
            {
                LearnerCourseDto lc = new LearnerCourseDto(
                        username,
                        getCourseNameById(rst.getInt(1)),
                        rst.getDouble(2),
                        rst.getDouble(3),
                        rst.getString(4),
                        String.valueOf(rst.getDate(5))
                );
                dto.add(lc);
            }

            return dto;
        }
        catch(SQLException e)
        {
            IO.println(e.getMessage());
        }
        return null;
    }

    private String getCourseNameById(int courseId) {
        Connection conn = DbConnection.DbConnect();
        try{

            String sql = """
                    select name from course where id = ?
                    """;
            PreparedStatement psmt = conn.prepareStatement(sql);
            psmt.setInt(1,courseId);
            ResultSet rst = psmt.executeQuery();
            rst.next();
            String name = rst.getString(1);
            return name;

        }
        catch(SQLException e)
        {
            IO.println(e.getMessage());
        }
        return null;
    }
}
