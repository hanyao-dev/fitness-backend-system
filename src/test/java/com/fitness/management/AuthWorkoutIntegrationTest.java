package com.fitness.management;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fitness.management.repository.UserRepository;
import com.fitness.management.repository.WorkoutLogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AuthWorkoutIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WorkoutLogRepository workoutLogRepository;

    @BeforeEach
    void setUp() {
        workoutLogRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void registerCreatesUserAndReturnsJwt() throws Exception {
        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username": "ricky",
                                  "email": "ricky@example.com",
                                  "password": "password123"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.tokenType").value("Bearer"))
                .andExpect(jsonPath("$.user.username").value("ricky"));

        assertThat(userRepository.existsByUsername("ricky")).isTrue();
    }

    @Test
    void duplicateUsernameReturnsConflict() throws Exception {
        registerAndGetToken("ricky", "ricky@example.com");

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username": "ricky",
                                  "email": "another@example.com",
                                  "password": "password123"
                                }
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Username is already taken"));
    }

    @Test
    void protectedProfileRequiresJwtAndReturnsCurrentUser() throws Exception {
        mockMvc.perform(get("/user/me"))
                .andExpect(status().isForbidden());

        String token = registerAndGetToken("ricky", "ricky@example.com");

        mockMvc.perform(get("/user/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("ricky"))
                .andExpect(jsonPath("$.email").value("ricky@example.com"));
    }

    @Test
    void authenticatedUserCanCreateUpdateListAndDeleteWorkout() throws Exception {
        String token = registerAndGetToken("ricky", "ricky@example.com");

        MvcResult createResult = mockMvc.perform(post("/workouts")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "date": "2026-07-02",
                                  "type": "chest",
                                  "exercises": [
                                    {
                                      "name": "Bench Press",
                                      "sets": 4,
                                      "reps": 8,
                                      "weight": 80.0
                                    }
                                  ]
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.type").value("chest"))
                .andExpect(jsonPath("$.exercises[0].name").value("Bench Press"))
                .andReturn();

        long workoutId = objectMapper.readTree(createResult.getResponse().getContentAsString()).get("id").asLong();

        mockMvc.perform(put("/workouts/{id}", workoutId)
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "date": "2026-07-03",
                                  "type": "legs",
                                  "exercises": [
                                    {
                                      "name": "Squat",
                                      "sets": 5,
                                      "reps": 5,
                                      "weight": 100.0
                                    }
                                  ]
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("legs"))
                .andExpect(jsonPath("$.exercises[0].name").value("Squat"));

        mockMvc.perform(get("/workouts")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(workoutId));

        mockMvc.perform(delete("/workouts/{id}", workoutId)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());

        assertThat(workoutLogRepository.findById(workoutId)).isEmpty();
    }

    private String registerAndGetToken(String username, String email) throws Exception {
        MvcResult result = mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "username": "%s",
                                  "email": "%s",
                                  "password": "password123"
                                }
                                """.formatted(username, email)))
                .andExpect(status().isCreated())
                .andReturn();

        JsonNode response = objectMapper.readTree(result.getResponse().getContentAsString());
        return response.get("token").asText();
    }
}
