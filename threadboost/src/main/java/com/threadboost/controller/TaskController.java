package com.threadboost.controller;

import java.awt.datatransfer.SystemFlavorMap;
import java.util.concurrent.ExecutorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.threadboost.service.TaskService;

@RestController
public class TaskController {
	
	@Autowired
	private TaskService taskService;
	
	@Autowired
	private ExecutorService executorService;
	
	//  Blocking API 
	@GetMapping("/blocking")
	public String blocking() {
		
		long start = System.currentTimeMillis();
		
		taskService.task("Task-1");
		taskService.task("Task-2");
		taskService.task("Task-3");
		
		long time = System.currentTimeMillis() - start;
		
		return "Blocking Time : " + time + " ms ";
		
	}
	
	// Non Blocking API 
	@GetMapping("/nonblocking")
	public String nonBlocking() {
		
		long start = System.currentTimeMillis();
		
		executorService.submit(() -> taskService.task("task-1"));
		executorService.submit(() -> taskService.task("Task-2"));
		executorService.submit(() -> taskService.task("Task-3"));
		
		long time = System.currentTimeMillis();
		
		return "Non-Blocking Triggered in : " + time + " ms ";
	}
	
}
