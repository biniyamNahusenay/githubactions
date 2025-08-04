package com.example.demo;

import com.example.demo.service.HelloService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HelloServiceTest {

    private final HelloService helloService = new HelloService();

    @Test
    void testSayHello() {
        String result = helloService.sayHello("Biniyam");
        assertEquals("Hello, Biniyam", result);
    }
}
