package com.user_project_task_management.day3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class Day3Application {

	public static void main(String[] args) {
		SpringApplication.run(Day3Application.class, args);
	}

}
