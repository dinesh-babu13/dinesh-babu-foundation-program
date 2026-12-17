package com.dao.impl;

import com.dao.InstructorDao;
import com.dto.CourseDto;
import com.entity.Address;
import com.entity.Contact;
import com.repository.AdminRepository;
import com.repository.InstructorRepository;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;

import java.sql.SQLException;
import java.util.List;

public class InstructorDaoImpl implements InstructorDao {
    AdminRepository adminRepository = new AdminRepository();
    InstructorRepository instructorRepository = new InstructorRepository();
    @Override
    public List<CourseDto> getCourseByInstructor(String username) {
        List<CourseDto> list = adminRepository.getAllCourseInfo();
        return list.stream()
                .filter(c -> c.instructorName().equals(username))
                .toList();
    }

    @Override
    public void updateContact(Contact contact,String username) {
        try {
            instructorRepository.updateContact(username,contact);
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
    }

    public void updateAddress(String username, Address address)
    {
        try{
            instructorRepository.updateAddress(username, address);
        }
        catch (SQLException e)
        {
            IO.println(e.getMessage());
        }
    }
}
