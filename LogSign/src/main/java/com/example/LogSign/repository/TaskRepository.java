package com.example.LogSign.repository;

import com.example.LogSign.Entity.Task;
import com.example.LogSign.Entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByMentorEmail(String mentorEmail);

    List<Task> findByPatEmail(String patEmail);

    List<Task> findByMentorEmailAndPatEmail(String mentorEmail, String patEmail);

    boolean existsByMentorEmailAndPatEmailAndStatus(
            String mentorEmail,
            String patEmail,
            TaskStatus status
    );
    void deleteByMentorEmailAndPatEmail(String mentorEmail, String patEmail);
}
