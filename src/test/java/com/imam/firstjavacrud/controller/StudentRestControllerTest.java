package com.imam.firstjavacrud.controller;

import com.imam.firstjavacrud.model.Student;
import com.imam.firstjavacrud.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudentRestControllerTest {

    private static final String STATISTICS_URL = "/api/students/statistics";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository repository;

    @BeforeEach
    void clearStudents() {
        repository.deleteAll();
    }

    @Test
    void statisticsEndpointReturnsOk() throws Exception {
        mockMvc.perform(get(STATISTICS_URL))
                .andExpect(status().isOk());
    }

    @Test
    void statisticsEndpointExposesContributorStudentId() throws Exception {
        mockMvc.perform(get(STATISTICS_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contributorStudentId", is("68899")));
    }

    @Test
    void totalStudentsReflectsNumberOfStudentsInDatabase() throws Exception {
        repository.saveAll(List.of(
                new Student("John Smith", "john@example.com", "Computer Science"),
                new Student("Anna Nowak", "anna@example.com", "Information Technology"),
                new Student("Piotr Kowalski", "piotr@example.com", "Computer Science")
        ));

        mockMvc.perform(get(STATISTICS_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalStudents", is((int) repository.count())))
                .andExpect(jsonPath("$.totalStudents", is(3)))
                .andExpect(jsonPath("$.contributorStudentId", is("68899")));
    }

    @Test
    void totalStudentsIsZeroWhenDatabaseIsEmpty() throws Exception {
        mockMvc.perform(get(STATISTICS_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalStudents", is(0)))
                .andExpect(jsonPath("$.contributorStudentId", is("68899")));
    }
}
