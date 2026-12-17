package com.dao;

import com.entity.Student;
import com.enums.SortingDirection;

import java.util.List;

public interface MySampleDao {
    List<String> getCityFromStudentList(List<Student> list);
    long countStudentsByCity(List<Student> list, String city);
    List<Student>  sortStudentByAge(List<Student> list, SortingDirection direction);
}
