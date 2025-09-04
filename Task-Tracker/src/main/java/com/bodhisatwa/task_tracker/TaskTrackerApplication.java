package com.bodhisatwa.task_tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaskTrackerApplication {

	public static void main(String[] args) {

		SpringApplication.run(TaskTrackerApplication.class, args);
		System.out.println("Hello from Task Tracker!!!");
	}
}
