package com.hcl.assignment8.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcl.assignment8.dto.StudentRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createsStudentAndRetrievesItThroughRestApi() throws Exception {
        StudentRequest request = new StudentRequest("Meena", 76);

        MvcResult createResult = mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Meena"))
                .andExpect(jsonPath("$.marks").value(76))
                .andExpect(jsonPath("$.grade").value("B"))
                .andReturn();

        String responseBody = createResult.getResponse().getContentAsString();
        long studentId = objectMapper.readTree(responseBody).get("id").asLong();

        mockMvc.perform(get("/api/students/{id}", studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(studentId))
                .andExpect(jsonPath("$.name").value("Meena"));
    }

    @Test
    void rejectsInvalidMarksAtRestBoundary() throws Exception {
        String invalidRequest = """
                {"name":"Invalid Student","marks":120}
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequest))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returnsNotFoundForUnknownStudent() throws Exception {
        mockMvc.perform(get("/api/students/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }
}
