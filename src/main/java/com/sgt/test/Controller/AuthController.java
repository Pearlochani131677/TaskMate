//package com.sgt.test.Controller;
//import com.sgt.test.Model.User;
//import com.sgt.test.Service.AuthService;
//import org.apache.tomcat.util.http.parser.Cookie;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Map;
//
//@RestController
//public class AuthController {
//    @Autowired
//    AuthService authService;
//    @CrossOrigin(origins="http://localhost:4200/")
//    @PostMapping("/register")
//    public void register(@RequestBody User user){
//        authService.register(user);
//    }
//
//    @CrossOrigin(origins="http://localhost:4200/")
//    @PostMapping("/login")
//    public Map<String,Object> login(@RequestBody User user){
//        System.out.println(user);
//        return authService.login(user);
//    }
//    //@CrossOrigin(origins="http://localhost:4200/")
//
//    public Map<String,Object> validateToken(Cookie[] cookies){
//            return
//    }
//    public
//}


package com.sgt.test.Controller;

import com.sgt.test.Model.User;
import com.sgt.test.Service.AuthService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class AuthController{
    @Autowired
    AuthService authService;

    @CrossOrigin(origins="http://localhost:4200/")
    @PostMapping("/register")
    public void register(@RequestBody User user){
        authService.register(user);
    }

    @CrossOrigin(origins="http://localhost:4200/")
    @PostMapping("/login")
    public Map<String,Object> login(@RequestBody User user){
        System.out.println(user);
        return authService.login(user);
    }

    @CrossOrigin(origins="http://localhost:4200/")
    @GetMapping("/validateToken")
    public Map<String,Object> validateToken(HttpServletRequest request){
        Cookie[] cookies = request.getCookies();
        return authService.validateToken(cookies);
    }


    @CrossOrigin(origins="http://localhost:4200/")
    @PostMapping("/forgot")
    public ResponseEntity<String> validateAndSendEmail(@RequestBody Map<String,String> emailBody){
        String email = emailBody.get("email");
        authService.validateAndSendEmail(email);
        return ResponseEntity.ok("If the email exists, a reset link has been sent.");
    }


    @CrossOrigin(origins="http://localhost:4200/")
    @GetMapping("/tasks")
    public List<Map<String, Object>> getTasks(@RequestParam int userId){
        return authService.getTasks(userId);
    }

    @CrossOrigin(origins="http://localhost:4200/")
    @GetMapping("/validate/{token}")
    public Map<String, Object> validateLinkToken(@PathVariable("token") String token){
        System.out.println(token);
        return authService.validateLinkToken(token);
    }

}
