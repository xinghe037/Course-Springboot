package com.itheima.coursespringboot;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//Apifox测试连接
@RestController
public class TestController {
    @GetMapping("/test")
    public String test(){
        return "ok";
    }
}
