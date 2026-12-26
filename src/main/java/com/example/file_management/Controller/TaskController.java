package com.example.file_management.Controller;

import com.example.file_management.Service.TaskService;
import com.example.file_management.entity.task;
import com.example.file_management.enums.TaskStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;
    @PostMapping
    public ResponseEntity<task> createTask(@Valid @RequestBody task t){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.createTask(t));
    }
    @GetMapping
    public ResponseEntity<List<task>> getALlTask(){
        return ResponseEntity.ok(
                taskService.getAllTask()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<task> getTaskById(@PathVariable Long id){
        return ResponseEntity.ok(taskService.getTaskById(id));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void>  deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<task> update(@PathVariable Long id, @RequestParam task update){
        return ResponseEntity.ok(taskService.updateTask(id,update));
    }
}
