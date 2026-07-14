package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

//课程实体类Course
//对应course表

//这三个注解都是 Lombok 提供的，用来省去写样板代码的麻烦
@Data //一次性帮你生成：所有字段的 getter/setter方法, toString() 方法, equals() 和 hashCode() 方法
@NoArgsConstructor //作用：帮你生成一个无参构造方法。
@AllArgsConstructor //作用：帮你生成一个全参构造方法，参数顺序和你定义的字段顺序一致
public class Course {
//    课程id
    private Integer id;
//    课程名
    private String name;
//    授课老师工号
    private String userId;
//    最大选课人数
    private Integer maxNumber;
//    上课时间
    private String classTime;

//    数据创建时间
    private LocalDateTime createTime;
//    数据更新时间
    private LocalDateTime updateTime;
}
