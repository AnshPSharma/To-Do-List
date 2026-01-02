package com.example.LogSign.service;

import com.example.LogSign.Entity.Role;
import com.example.LogSign.Entity.Task;
import com.example.LogSign.Entity.TaskStatus;
import com.example.LogSign.Entity.User;
import com.example.LogSign.repository.TaskRepository;
import com.example.LogSign.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public Task createTask(String title, String mentorEmail, String patEmail) {
        User pat = userRepository.findByEmail(patEmail)
                .orElseThrow(() -> new RuntimeException("PAT does not exist"));

        if (pat.getRole() != Role.PAT) {
            throw new RuntimeException("User is not a PAT");
        }

        return taskRepository.save(
                Task.builder()
                        .title(title)
                        .mentorEmail(mentorEmail)
                        .patEmail(patEmail)
                        .status(TaskStatus.PENDING)
                        .build()
        );
    }

    public List<Task> getTasksForMentor(String mentorEmail) {
        return taskRepository.findByMentorEmail(mentorEmail);
    }

    public List<Task> getTasksForPat(String patEmail) {
        return taskRepository.findByPatEmail(patEmail);
    }

    public void markDone(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(TaskStatus.DONE);
        taskRepository.save(task);
    }

    public void deleteTaskList(String mentorEmail, String patEmail) {
        boolean hasPending = taskRepository
                .existsByMentorEmailAndPatEmailAndStatus(
                        mentorEmail,
                        patEmail,
                        TaskStatus.PENDING
                );

        if (hasPending) {
            throw new RuntimeException("Cannot delete list. Pending tasks exist.");
        }

        taskRepository.deleteByMentorEmailAndPatEmail(mentorEmail, patEmail);
    }
}
