package com.dao.impl;

import com.dao.MySampleDao;
import com.entity.Student;
import com.enums.SortingDirection;
import com.exception.InvalidInputException;

import java.util.Comparator;
import java.util.List;

public class MySampleDaoImpl implements MySampleDao {
    @Override
    public List<String> getCityFromStudentList(List<Student> list) {
        if(list == null || list.isEmpty())
        {
            throw new InvalidInputException("list cannot be null or empty");
        }
        return list.stream()
                .map(Student :: getCity)
                .distinct()
                .toList();
    }

    @Override
    public long countStudentsByCity(List<Student> list, String city) {
        if(list == null || list.isEmpty())
        {
            throw new InvalidInputException("list cannot be null or empty");
        }
        if(city == null)
        {
            throw new InvalidInputException("city cannot be as null");
        }
        return list.stream().filter(s->s.getCity().equals(city))
                .count();
    }

    @Override
    public List<Student> sortStudentByAge(List<Student> list, SortingDirection direction) {
        if(list == null || list.isEmpty())
        {
            throw new InvalidInputException("list cannot be null or empty");
        }
        if(direction == null)
        {
            throw new InvalidInputException("Direction cannot be null");
        }
        if(direction == SortingDirection.ASC)
        {
            return list.stream()
                    .sorted((s1,s2) -> (s1.getAge()-s2.getAge()))
                    .toList();
        }
        else{
            return list.stream()
                    .sorted((s1,s2)->(s2.getAge() - s1.getAge()))
                    .toList();
        }
    }
}
