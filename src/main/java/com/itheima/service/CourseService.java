package com.itheima.service;

import com.itheima.pojo.Course;

import java.util.List;

public interface CourseService {

//    课程列表查询（管理员），返回类型List<Course>
    public List<Course> findAllCourses();


//    删除课程（管理员），根据传入id删除课程，无返回值
    void deleteCourseById(Integer id);


//    添加课程（管理员），无返回值
    void addCourse(Course course);
}
