package com.example.taskmanager;

import com.example.taskmanager.config.AppConfig;
import com.example.taskmanager.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = AppConfig.class)
public class TaskManagerIntegrationTest {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private TaskService taskService;

    @Test
    void contextLoads() {
        assertNotNull(context, "ApplicationContext should be loaded");
        assertNotNull(taskService, "TaskService bean should be injected");
        System.out.println("Context loaded successfully!");
    }
}
