package com.sgt.test.Controller;

import com.sgt.test.Model.Student;
import com.sgt.test.Service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class DemoController {
    @Autowired
    DemoService demoservice;
    //localhost:8082/test
    //response Hello
    //req has type 'get' and thats why we can see hello on browser too
    @GetMapping("/test")
    public DemoService getMessage(){
        return demoservice;
    }
    
    @GetMapping("/s")
    public DemoService getStudent(){
        return demoservice;
    }


    @CrossOrigin(origins="http://127.0.0.1:5500/")
    @GetMapping("/student/{id}")
    public DemoService getList(@PathVariable("id") int id) {
        return demoservice;
    }

    @GetMapping("/comments")
    public List<Map<String,Object>> fetchComments(){
        return demoservice.fetchComments();
    }
}
