package com.itheima.controller;


import com.itheima.pojo.Course;
import com.itheima.pojo.Result;
import com.itheima.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
public class CourseController {

    @Autowired
    CourseService courseService;



//    课程列表查询（管理员）
    @GetMapping("/courses")
//    前端通过 http://localhost:8080/courses 来请求，注意是GET请求方式
    public Result findAllCourses(){
        System.out.println("findAllCourse课程列表查询（管理员）");
        System.out.println("查询所有课程");
        List<Course> CourseList = courseService.findAllCourses();
        return Result.success(CourseList);
    }



//    删除课程（管理员），根据传入id删除课程
    @DeleteMapping("/courses")
//    前端通过 http://localhost:8080/courses?id=11 来删除课程，注意是DELETE请求方式
//    注解@RequestParam接收Query 查询参数，请求参数名 id 与形参变量名 id 相同可省略
    public Result deleteCourseById(@RequestParam Integer id){
        System.out.println("deleteCourse删除课程（管理员）根据传入id删除课程");
        System.out.println("删除id为："+id+"的课程");
        courseService.deleteCourseById(id);
        return Result.success();
    }


//    @RequestBody接收json请求体
    public static Result addCourse(@RequestBody Course course){
        System.out.println("addCourse添加课程（管理员）");
        System.out.println("添加课程："+course);
        courseService.addCourse(course);
        return Result.success();
    }
}
