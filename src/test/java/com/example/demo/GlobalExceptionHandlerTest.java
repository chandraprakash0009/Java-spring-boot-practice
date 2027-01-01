package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturn404WhenUserDoesNotExist() throws Exception {
        mockMvc.perform(get("/users/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(
                        "User not found with id: 999"
                ));
    }

    @Test
    void shouldReturn400WhenUserIdIsInvalid() throws Exception {
        mockMvc.perform(get("/users/jhb"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(
                        "Invalid value for parameter: id"
                ));
    }

    @Test
    void shouldReturn500ForGeneralException() throws Exception {
        mockMvc.perform(get("/users/test-error"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string(
                        "Something went wrong on the server"
                ));
    }
}
