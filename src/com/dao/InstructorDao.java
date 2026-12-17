package com.dao;

import com.dto.CourseDto;
import com.entity.Address;
import com.entity.Contact;

import java.util.List;

public interface InstructorDao {
    List<CourseDto> getCourseByInstructor(String username);
    void updateContact(Contact contact,String username);

    void updateAddress(String username, Address address);
}
