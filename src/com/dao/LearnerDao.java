package com.dao;

import com.dto.CourseDto;
import com.dto.LearnerCourseDto;
import com.entity.LearnerCourse;

import java.util.List;
import java.util.Map;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();
    void enrollCourse(String username, int courseId, LearnerCourse lc);

    List<LearnerCourseDto> getEnrolledCourses(String username);
}
