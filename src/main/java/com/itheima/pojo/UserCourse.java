package com.itheima.pojo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;


//学生选课表实体类
//对应us选课中间表


//这三个注解都是 Lombok 提供的，用来省去写样板代码的麻烦
@Data //一次性帮你生成：所有字段的 getter/setter方法, toString() 方法, equals() 和 hashCode() 方法
@NoArgsConstructor //作用：帮你生成一个无参构造方法。
@AllArgsConstructor //作用：帮你生成一个全参构造方法，参数顺序和你定义的字段顺序一致
public class UserCourse {
    private String id;
//    学生id，对应user表的userId
    private String userId;
//    课程id，对应course表的id
    private String courseId;
//    平时分
    private double sual_score;
//    期末成绩
    private double exam_score;
//    总成绩
    private double total_score;

    private LocalDate createTime;
    private LocalDate updateTime;
}
