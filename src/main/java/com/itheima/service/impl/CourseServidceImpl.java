package com.itheima.service.impl;

import com.itheima.mapper.CourseMapper;
import com.itheima.pojo.Course;
import com.itheima.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseServidceImpl implements CourseService {
    @Autowired
    CourseMapper courseMapper;

//    课程列表查询（管理员）
    @Override
    public List<Course> findAllCourses() {
        return courseMapper.selectAllCourse();
    }


//    删除课程（管理员），根据传入id删除课程
    @Override
    public void deleteCourseById(Integer id) {
        courseMapper.deleteCourseById(id);

    }

//    添加课程（管理员），无返回值
    @Override
    public void addCourse(Course course) {
        course.setCreateTime(LocalDateTime.now());//LocalDateTime.now()获取当前数据;
        courseMapper.insert(course);
    }
}
