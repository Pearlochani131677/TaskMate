package com.sgt.test.Repository;

import com.sgt.test.Model.Task;
import com.sgt.test.Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class ToDoRepository {
    @Autowired
    JdbcTemplate jdbcTemplate;
    public List<Map<String, Object>> getTasks(int userId) {
        return jdbcTemplate.queryForList("SELECT * FROM Tasks WHERE userId = ?", userId);
//        return jdbcTemplate.queryForList("Select * from Tasks Where userid=?",user.getuserId);
    }



    public void editTask(Task task) {
        jdbcTemplate.update("UPDATE Tasks SET isCompleted = ?, task = ? WHERE id = ?",
                task.getisCompleted() ? 1 : 0, task.getDescription(), task.getId());
        System.out.println("Update Successful");
    }

    public void toggleTask(int id,boolean isCompleted) {
        jdbcTemplate.update("UPDATE Tasks SET isCompleted = ? WHERE id = ?", isCompleted,id);
        System.out.println("Update Successful");
    }


    public void create(Task task){
        jdbcTemplate.update("INSERT INTO Tasks (task, isCompleted) VALUES (?,?,?)",task.getDescription(),task.getisCompleted(),task.getUserid());
        System.out.println("Insertion successful");
    }
}