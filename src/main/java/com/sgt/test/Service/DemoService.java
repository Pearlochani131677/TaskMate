package com.sgt.test.Service;

import com.sgt.test.Model.Student;
import com.sgt.test.Repository.DemoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class DemoService {
    @Autowired
    DemoRepository demorepository;
    public String getMessage(){
        return "Hello";
    }

    @GetMapping("/s")
    public Student getStudent(){
        return new Student(1,"test");
    }


    public Student getList(@PathVariable("id") int id) {
        List<Student> s = new ArrayList<>();
        Student s1=new Student(1,"Gayatri");
        Student s2=new Student(2,"Pearl");
        Student s3=new Student(3,"Nishika");
        s.add(s1);
        s.add(s2);
        s.add(s3);
        for(Student st:s){
            if(st.getId()==id){
                return st;
            }
        }
        return null;
    }

    public List<Map<String,Object>>
    fetchComments(){
        return demorepository
                .fetchComments();
    }

}
