package com.tasking.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tasking.management.model.Task;
import com.tasking.management.service.TaskService;


@RestController
public class TaskController {
  
	@Autowired
	TaskService taskService;
	
	//Get all tasks, both done and running
	@GetMapping("/getTasks")
	public ResponseEntity<List<Task>> getTasks() {
			List<Task> allTasks = taskService.getAllTasks();
			return new ResponseEntity<>(allTasks, HttpStatus.OK);
	}
	
	//Create a new task
	@PostMapping("/createTask")
	public ResponseEntity<Task> createTask(@RequestBody Task task) {
		//System.out.println(task + "Checking the task to see if it has isDone");
			Task taskCreated = taskService.createATask(task);
			return new ResponseEntity<>(taskCreated, HttpStatus.CREATED);
	}
	
	//Get a particular task by its Id
	@GetMapping("/getTasks/{id}")
	public ResponseEntity<Task> getOneTask(@PathVariable("id") Long id){
			Task task = taskService.getAtask(id);
			return new ResponseEntity<>(task, HttpStatus.OK);
	}
	
	//Update a task
	@PutMapping("/updateTask/{id}")
	public ResponseEntity<Task> updateTask(@PathVariable("id") Long id, @RequestBody Task incomingUpdatedTask) {
		Task updatedTask = taskService.updateTask(id, incomingUpdatedTask);
		return new ResponseEntity<>(updatedTask, HttpStatus.OK);
	}
	
	//Delete a task
	@DeleteMapping("/deleteTask/{id}")
	public ResponseEntity<String> deleteTask(@PathVariable("id") Long id) {
		taskService.deleteTask(id);
		return new ResponseEntity<>("Task Deleted Successfully", HttpStatus.OK);
	}
}
