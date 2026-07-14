package com.itheima.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

//用户实体类User
//对应user表

//这三个注解都是 Lombok 提供的，用来省去写样板代码的麻烦
@Data //一次性帮你生成：所有字段的 getter/setter方法, toString() 方法, equals() 和 hashCode() 方法
@NoArgsConstructor //作用：帮你生成一个无参构造方法。
@AllArgsConstructor //作用：帮你生成一个全参构造方法，参数顺序和你定义的字段顺序一致
public class User {
    private Integer id;
    private String name;
//    学号工号账号
    private String userId;
    private String password;
    private String gender;
    private String role;
//    学院
    private String department;
//    专业，学生专属
    private String job;
//    年级，学生专属
    private String grade;


//    使用集合存放一个学生的多个选课记录
//    泛型UserCourse是自己定义的数据类型
    private List<UserCourse> userCourseList;
}
