package com.itheima.mapper;

import com.itheima.pojo.Course;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CourseMapper {
//      课程列表查询（管理员）
    @Select("select * from Course")
    List<Course> selectAllCourse();


//    删除课程（管理员）根据传入id删除课程
    @Delete("delete from Course Where id=#{id}")
    void deleteCourseById(Integer id);
}
