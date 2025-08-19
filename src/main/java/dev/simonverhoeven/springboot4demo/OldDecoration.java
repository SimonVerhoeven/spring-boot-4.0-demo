package dev.simonverhoeven.springboot4demo;

import org.springframework.stereotype.Component;

@Component
public class OldDecoration {

//    @Bean
//    public TaskDecorator customTaskDecorator() {
//        return runnable -> {
//            final var secondDecorator = secondDecorator().decorate(runnable);
//            return firstDecorator().decorate(secondDecorator);
//        };
//    }
//
//    public TaskDecorator firstDecorator() {
//        return runnable -> () -> {
//            System.out.println("First");
//            runnable.run();
//        };
//    }
//
//    public TaskDecorator secondDecorator() {
//        return runnable -> () -> {
//            System.out.println("Second");
//            runnable.run();
//        };
//    }
}
