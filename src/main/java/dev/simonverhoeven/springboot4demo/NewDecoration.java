package dev.simonverhoeven.springboot4demo;

import org.springframework.context.annotation.Bean;
import org.springframework.core.annotation.Order;
import org.springframework.core.task.TaskDecorator;
import org.springframework.stereotype.Component;

@Component
public class NewDecoration {
    
    @Bean
    @Order(1)
    public TaskDecorator firstDecorator() {
        return runnable -> () -> {
            System.out.println("First");
            runnable.run();
        };
    }

    @Bean
    @Order(2)
    public TaskDecorator secondDecorator() {
        return runnable -> () -> {
            System.out.println("Second");
            runnable.run();
        };
    }
}
