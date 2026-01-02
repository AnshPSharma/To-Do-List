package com.example.LogSign.controller;

import com.example.LogSign.Entity.Task;
import com.example.LogSign.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping("/mentor")
    public ResponseEntity<?> addTask(
            @RequestParam String title,
            @RequestParam String patEmail,
            Authentication auth
    ) {
        try {
            return ResponseEntity.ok(
                    service.createTask(title, auth.getName(), patEmail)
            );
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping("/mentor")
    public ResponseEntity<List<Task>> mentorTasks(Authentication auth) {
        return ResponseEntity.ok(service.getTasksForMentor(auth.getName()));
    }

    @GetMapping("/pat")
    public ResponseEntity<List<Task>> patTasks(Authentication auth) {
        return ResponseEntity.ok(service.getTasksForPat(auth.getName()));
    }

    @PutMapping("/{id}/done")
    public ResponseEntity<?> markDone(@PathVariable Long id) {
        service.markDone(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/mentor")
    public ResponseEntity<?> deleteTaskList(
            @RequestParam String patEmail,
            Authentication auth
    ) {
        try {
            service.deleteTaskList(auth.getName(), patEmail);
            return ResponseEntity.ok().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
