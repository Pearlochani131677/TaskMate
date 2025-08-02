package com.sgt.test.Repository;

import com.sgt.test.Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class AuthRepository {
    @Autowired
    JdbcTemplate jdbcTemplate;

    public void register(User user){
        jdbcTemplate.update("EXEC sp_register_usertodo ?,?,?,?", user.getUsername(), user.getEmail(), user.getPassword(), user.getMobileno());
    }

    public Map<String, Object> login(User user){
        return jdbcTemplate.queryForMap("EXEC sp_login ?,?", user.getUsername(), user.getPassword());
    }

    public Map<String,Object> validateToken(String token, int userId){
        return jdbcTemplate.queryForMap("EXEC sp_validate_token ?,?", token, userId);
    }
    public Map<String,Object> validateAndSendEmail(String email){
        return jdbcTemplate.queryForMap("EXEC sp_validate_email ?",email);
    }



    public Map<String,Object> storeTokenForPasswordReset(String email, String token){
        return jdbcTemplate.queryForMap("EXEC sp_fwp_token ?", email);
    }
    public List<Map<String, Object>> getTasks(int userId){
        return jdbcTemplate.queryForList("EXEC sp_get_tasks ?", userId);
    }
    public Map<String,Object> generateFWPToken(String email){
        return jdbcTemplate.queryForMap("EXEC sp_fwp_token ?",email);
    }

//    public Map<String,Object> validateLinkToken(String token){
//        try {
//            return jdbcTemplate.queryForMap("Select * from usertodo where forgotToken=? and time_to_expire_for_forgot>=GETDATE()", token);
//        }catch(Exception e){
//            return new HashMap<>();
//        }
//    }

    public Map<String, Object> validateLinkToken(String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            Map<String, Object> result = jdbcTemplate.queryForMap(
                    "SELECT * FROM usertodo WHERE forgotToken = ? AND time_to_expire_for_forgot >= GETDATE()",
                    token
            );
            response.put("valid", true);
            response.put("user", result);
        } catch (Exception e) {
            response.put("valid", false);
        }
        return response;
    }

}
