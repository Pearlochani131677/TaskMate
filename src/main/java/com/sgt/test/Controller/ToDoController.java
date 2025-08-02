package com.sgt.test.Controller;

import com.sgt.test.Model.Task;
import com.sgt.test.Service.AuthService;
import com.sgt.test.Service.ToDoService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class ToDoController {
    @Autowired
    ToDoService todoservice;
    @CrossOrigin(origins="http://localhost:4200/",allowCredentials = "true")
    @GetMapping("/tasks/{userId}")
    public List<Map<String,Object>> getTasks(HttpServletRequest httpServletRequest, @PathVariable("userId") int userId){
        System.out.println();
//        Map<String,Object> result = AuthService.validateToken(httpServerletRequest.getCookies());
//        System.out.println(result);
//        if((Integer) result.get("validYN")==1) {
            return todoservice.getTasks(userId);
//        }
//        return new ArrayList<>();
    }


    @CrossOrigin(origins="http://localhost:4200/")
    @PostMapping("/create")
    public void create(@RequestBody Task body){
        System.out.println(body);
        todoservice.create(body);
    }

//Isse sab values hange ho skate hai par hume sirf taskstatus hi karna hai change toh iss wajah se hum abh patchvalue use karenege
    @CrossOrigin(origins="http://localhost:4200/")
    @PutMapping("/edit")
    public void editTask(@RequestBody Task body){
        todoservice.editTask(body);
    }

    //Specifc jo value dit karni hai wihi ho payegi
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    @PatchMapping("/toggle/{id}")
    public void toggleTask(@PathVariable("id") int id,@RequestBody Map<String,Object> body){
        todoservice.toggleTask(id,body);
    }
}
