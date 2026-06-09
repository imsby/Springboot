package com.grade.mapper;

import com.grade.entity.Score;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ScoreMapper {

    // 查询所有成绩
    @Select("SELECT * FROM score")
    List<Score> findAll();

    // 按班级查询成绩
    @Select("SELECT * FROM score WHERE class_name = #{className}")
    List<Score> findByClass(String className);

    // 新增成绩
    @Insert("INSERT INTO score(student_id, name, class_name, course, score, semester) " +
            "VALUES(#{studentId}, #{name}, #{className}, #{course}, #{score}, #{semester})")
    @Options(useGeneratedKeys = true, keyProperty = "id") // 自动返回自增ID
    int insert(Score score);

    // 更新成绩（支持多字段更新，而非仅分数）
    @Update("UPDATE score SET student_id=#{studentId}, name=#{name}, class_name=#{className}, " +
            "course=#{course}, score=#{score}, semester=#{semester} WHERE id=#{id}")
    int update(Score score);

    // 删除成绩
    @Delete("DELETE FROM score WHERE id=#{id}")
    int delete(Integer id);

    // 新增：按ID查询单条成绩（可选，用于校验数据）
    @Select("SELECT * FROM score WHERE id=#{id}")
    Score findById(Integer id);
}