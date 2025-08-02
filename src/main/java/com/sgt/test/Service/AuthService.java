package com.sgt.test.Service;

import com.sgt.test.Repository.AuthRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.Cookie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.sgt.test.Utils.AppConstants.FRONT_END_URL;

@Service
public class AuthService {
    @Autowired
    AuthRepository authRepository;

    @Autowired
    JavaMailSender javaMailSender;

    public void register(com.sgt.test.Model.User user) {
        authRepository.register(user);
    }

    public Map<String, Object> login(com.sgt.test.Model.User user) {
        return authRepository.login(user);
    }

    public Map<String, Object> validateToken(Cookie[] cookies) {
        if (cookies == null || cookies.length == 0) {
            throw new RuntimeException("No cookies found, authentication failed.");
        }

        Map<String, String> cookieMap = getCookieAsHashMap(cookies);

        String token = cookieMap.get("token");
        String userIdStr = cookieMap.get("userId");

        if (token == null || userIdStr == null) {
            throw new RuntimeException("Invalid token or user ID.");
        }

        int userId;
        try {
            userId = Integer.parseInt(userIdStr);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid user ID format.");
        }

        return authRepository.validateToken(token, userId);
    }

    public Map<String, String> getCookieAsHashMap(Cookie[] cookies) {
        Map<String, String> cookieMap = new HashMap<>();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookieMap.put(cookie.getName(), cookie.getValue());
            }
        }

        return cookieMap;
    }

    public List<Map<String, Object>> getTasks(int userId) {
        List<Map<String, Object>> tasks = authRepository.getTasks(userId);
        return (tasks != null) ? tasks : List.of(); // Return empty list if null
    }

//    public void validateAndSendEmail(String email){
//        //validate email
//        Map<String,Object> ans=authRepository.validateAndSendEmail(email);
//        System.out.println(ans);
//        if((Integer)(ans.get("validYN"))==1){
//            Map<String,Object> tokenMap=authRepository.generateFWPToken(email);
//            String token=(String)tokenMap.get("fwp_token");
//            System.out.println(tokenMap);
//            String link=generateLink(token);
//            System.out.println(link);
//        }
//
//    //generate token--save the token in db
//        //generate link
//        //send email
//    }
//    private String generateLink(String token){
//        System.out.println(token+ "Hello");
//        return FRONT_END_URL+token;
//
//    }


    public void validateAndSendEmail(String email) {
        // Validate email
        Map<String, Object> ans = authRepository.validateAndSendEmail(email);
        System.out.println("Email Validation Response: " + ans);

        if ((Integer) ans.get("validYN") == 1) {
            Map<String, Object> tokenMap = authRepository.generateFWPToken(email);
            System.out.println("Token Map: " + tokenMap);
            String token = (String) tokenMap.getOrDefault("fwp_token", tokenMap.get("fToken"));
            if (token == null) {
                throw new RuntimeException("Failed to generate reset token.");
            }
            System.out.println("Generated Token: " + token);
            String link = generateLink(token);
            System.out.println("Generated Reset Link: " + link);

            sendMail(link, "ochanipearl@gmail.com");
        }
    }

    public void sendMail(String link,String email){
        System.out.println(email);
        MimeMessage mimeMessage=javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper=new MimeMessageHelper(mimeMessage);

        try{
            mimeMessageHelper.setSubject("Forgot password Link-Active for 30 minutes only!!");
            mimeMessageHelper.setText("Your link is:- "+link);
            mimeMessageHelper.setTo(email);
        }catch(MessagingException e){
            throw new RuntimeException(e);
        }
        javaMailSender.send(mimeMessage);
    }

    private String generateLink(String token) {
        if (token == null) {
            throw new RuntimeException("Token is null in generateLink method.");
        }
        return FRONT_END_URL + token;
    }


    public Map<String,Object> validateLinkToken(String token){
        return authRepository.validateLinkToken(token);
    }
}
