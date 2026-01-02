package com.example.LogSign.controller;

import com.example.LogSign.Entity.Role;
import com.example.LogSign.security.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtUtil jwtUtil;

    @Test
    void mentorCanAccessMentorTasks() throws Exception {
        String token = jwtUtil.generateToken(
                "mentor@test.com",
                Role.MENTOR
        );

        mockMvc.perform(
                get("/api/tasks/mentor")
                        .header("Authorization", "Bearer " + token)
        ).andExpect(status().isOk());
    }

    @Test
    void patCannotAccessMentorTasks() throws Exception {
        String token = jwtUtil.generateToken(
                "pat@test.com",
                Role.PAT
        );

        mockMvc.perform(
                get("/api/tasks/mentor")
                        .header("Authorization", "Bearer " + token)
        ).andExpect(status().isForbidden());
    }
}
