package com.sgt.test.Service;

import com.sgt.test.Model.Task;
import com.sgt.test.Repository.ProductRepository;
import com.sgt.test.Repository.ToDoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@Service
public class ToDoService {
    @Autowired
    ToDoRepository todorepository;
    public List<Map<String, Object>> getTasks(int userId) {
        return todorepository.getTasks(userId);
    }

    public void create(Task task){
        if(task.getDescription()!=null){
            todorepository.create(task);
        }
        else{
            System.out.println("Invalid values");
        }
    }

    public void editTask(@RequestBody Task body) {
        todorepository.editTask(body);
    }

    public void toggleTask(int id,Map<String,Object> body) {
        boolean isCompleted=(boolean)body.get("isCompleted");
        todorepository.toggleTask(id,isCompleted);
    }
}
