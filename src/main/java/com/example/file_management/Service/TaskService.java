package com.example.file_management.Service;

import com.example.file_management.entity.task;
import com.example.file_management.enums.TaskPriority;
import com.example.file_management.enums.TaskStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {
    private final List<task> tasks=new ArrayList<>();
    private Long idcounter=1L;
    public task createTask(task t){
        t.setId(idcounter++);
        t.setStatus(TaskStatus.TODO);
        if(t.getPriority()==null){
            t.setPriority(TaskPriority.MEDIUM);
        }
        t.setC(LocalDateTime.now());
        t.setU(LocalDateTime.now());
        tasks.add(t);
        return t;
    }
    public List<task> getAllTask(){
        return tasks;
    }
    public task getTaskById(Long id){
        for(int i=0;i<tasks.size();i++) {
            if (tasks.get(i).getId().equals(id)) {
                return tasks.get(i);
            }
        }
        return null;
    }
    public task updateTask(Long id,task update){
        task t=null;
        for(int i=0;i<tasks.size();i++){
            if(tasks.get(i).equals(id)){
                t=tasks.get(i);
            }
        }
        t.setTitle(update.getTitle());
        t.setDescription(update.getDescription());
        t.setPriority(update.getPriority());
        t.setDueDate(update.getDueDate());
        t.setU(update.getU());
        return t;
    }
    public void deleteTask(Long id){
        for(int i=0;i<tasks.size();i++){
            if(tasks.get(i).equals(id)){
                tasks.remove(i);
            }
        }
    }
}
