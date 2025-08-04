package com.example.demo;

import com.example.demo.controller.HelloController;
import com.example.demo.service.HelloService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private HelloService helloService;

    @Test
    void sayHello_ReturnsGreeting() throws Exception {
        when(helloService.sayHello("Bini")).thenReturn("Hello, Bini");

        mockMvc.perform(get("/api/hello/Bini"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, Bini"));
    }
}