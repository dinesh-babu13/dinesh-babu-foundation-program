package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.LearnerCourseDto;
import com.entity.LearnerCourse;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDao {
    AdminRepository adminRepository = new AdminRepository();
    LearnerRepository learnerRepository = new LearnerRepository();

    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        List<CourseDto> listCourses = adminRepository.getAllCourseInfo();

        return listCourses.stream()
                .collect(Collectors.groupingBy(CourseDto::instructorName));
    }

    @Override
    public void enrollCourse(String username, int courseId, LearnerCourse lc) {
        learnerRepository.enroll(username,courseId,lc);
    }

    @Override
    public List<LearnerCourseDto> getEnrolledCourses(String username) {
        return learnerRepository.getEnrolledCourse(username);
    }
}
