package com.dao;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.entity.Contact;
import com.entity.Instructor;
import com.entity.User;

import java.util.List;

public interface AdminDao {
    List<CourseDto> getAllCourseInfo();
    void onBoardInstructor(Instructor instructor);
    List<InstructorDto> getAllInstructorInfo();
    List<LearnerDto> getAllLearnerInfo();
    List<CourseDto> getCourseInfoByDepartment();
    public List<CourseDto> getCourseInfoWithSorting();
}
