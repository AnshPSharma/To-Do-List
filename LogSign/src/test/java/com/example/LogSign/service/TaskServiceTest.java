package com.example.LogSign.service;

import com.example.LogSign.Entity.Role;
import com.example.LogSign.Entity.Task;
import com.example.LogSign.Entity.TaskStatus;
import com.example.LogSign.Entity.User;
import com.example.LogSign.repository.TaskRepository;
import com.example.LogSign.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class TaskServiceTest {

    @Autowired
    private TaskService taskService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void shouldCreateTask() {
        userRepository.save(
                User.builder()
                        .name("PAT User")
                        .email("pat@mail.com")
                        .password("dummy")
                        .role(Role.PAT)
                        .build()
        );

        Task task = taskService.createTask(
                "Write tests",
                "mentor@mail.com",
                "pat@mail.com"
        );

        assertThat(task.getId()).isNotNull();
        assertThat(task.getStatus()).isEqualTo(TaskStatus.PENDING);
    }

    @Test
    void shouldMarkTaskAsDone() {
        userRepository.save(
                User.builder()
                        .name("PAT User")
                        .email("pat@mail.com")
                        .password("dummy")
                        .role(Role.PAT)
                        .build()
        );

        Task task = taskService.createTask(
                "Review PR",
                "mentor@mail.com",
                "pat@mail.com"
        );

        taskService.markDone(task.getId());

        Task updatedTask = taskRepository.findById(task.getId()).orElseThrow();

        assertThat(updatedTask.getStatus()).isEqualTo(TaskStatus.DONE);
    }
}
