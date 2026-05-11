package com.threadboost.service;

import org.springframework.stereotype.Service;

@Service
public class TaskService {
	
	public void task(String name) {
		try {
			System.out.println(name + "started on " + Thread.currentThread().getName());
			
			Thread.sleep(2000);
			
			System.out.println(name + "completed on " + Thread.currentThread().getName());
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}
