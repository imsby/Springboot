package com.grade.mapper;

import com.grade.entity.Student;
import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface StudentMapper {
    @Select("select * from student")
    List<Student> findAll();
}