package dev.simonverhoeven.springboot4demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpringBoot4DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBoot4DemoApplication.class, args);
	}

}
