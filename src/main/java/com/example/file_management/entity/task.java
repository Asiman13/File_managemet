package com.example.file_management.entity;

import com.example.file_management.enums.TaskPriority;
import com.example.file_management.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class task {
    private Long id;
    @NotBlank(message="Title cannot be empty")
    @Size(max=100)
    private String title;
    @Size(max=500)
    private String description;
    private TaskPriority priority=TaskPriority.MEDIUM;
    private TaskStatus status=TaskStatus.TODO;
    private LocalDateTime dueDate;
    private LocalDateTime c;
    private LocalDateTime u;

}
