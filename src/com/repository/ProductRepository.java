package com.repository;

import com.controller.ProductController;
import com.entity.Product;
import com.entity.Review;
import com.utility.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    public void getProductReview(int id, Review review) throws SQLException {
        Connection conn = DbConnection.DbConnect();
        try{
            conn.setAutoCommit(false);
            String sql ="insert into review(review_text,product_id) values (?,?)";
            PreparedStatement psmt = conn.prepareStatement(sql);
            psmt.setString(1,review.getReviewText());
            psmt.setInt(2,id);
            psmt.executeUpdate();
            conn.commit();
        }
        catch (SQLException e)
        {
            conn.rollback();
            IO.println(e.getMessage());
        }
    }
    public List<Review>  getReview(int id)
    {
        Connection conn = DbConnection.DbConnect();
        try{
            String sql = """
                    select id as 'reviewId',
                    review_text as 'reviewText',
                    product_id as 'productId'
                    from review where product_id = ?
                    """;
            PreparedStatement psmt = conn.prepareStatement(sql);
            psmt.setInt(1,id);
            ResultSet rst = psmt.executeQuery();
            List<Review> list = new ArrayList<>();
            while (rst.next())
            {
                Review review = new Review();
                review.setId(rst.getInt(1));
                review.setReviewText(rst.getString(2));
                list.add(review);
            }
            return list;
        } catch (Exception e) {
            IO.println(e.getMessage());
        }
        return null;
    }
}
