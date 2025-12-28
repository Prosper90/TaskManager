package com.tasking.management.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.tasking.management.model.Task;
import com.tasking.management.repository.TaskRepository;


@Service
public class TaskService {
	
	private final TaskRepository taskRepository;
	
	
	//make a constructor and initialize the taskRepository
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	

	public List<Task> getAllTasks() {
		return taskRepository.findAll();
	}
	
	public Task getAtask(Long id) {
	 Optional<Task> optionalTask = taskRepository.findById(id);
	 if(optionalTask.isEmpty()) {
		 throw new RuntimeException("Task doesn't exist");
	 }
	 
	 Task task = optionalTask.get();
	 
	 return task;
	 
	}
	
	public Task createATask(Task task) {
		
        LocalDate currentDateTime = LocalDate.now();
        
//        System.out.println(task.getIsDone() + "Checking the isDone value");
        
        if(task.getName() == null || task.getName().trim().isEmpty()) {
        	throw new IllegalArgumentException("Task name is required and cannot be empty");
        }
        
        if(task.getTask() == null || task.getTask().trim().isEmpty()) {
        	throw new IllegalArgumentException("Task description is requred and cannot be empty");
        }
        
        if (task.getIsDone() == null) {
            task.setIsDone(false);
        }
        
        if(task.getWillExpiry() == null) {
        	throw new IllegalArgumentException("Task expiry date is required");
        }
        
        if(currentDateTime.isAfter(task.getWillExpiry()) || currentDateTime.isEqual(task.getWillExpiry())) {
        	throw new RuntimeException("Expiry Date must be above now");
        };
        
		Task taskToReturnTask = taskRepository.save(task);
	   return taskToReturnTask;
	}
	
	public Task updateTask(Long Id, Task updatedTask) {
	  //First we find that specific task
		Optional<Task> optionalTask = taskRepository.findById(Id);
		
		if(optionalTask.isEmpty()) {
			throw new RuntimeException("Task not found");
		}
		
		Task task = optionalTask.get();
		
		if(updatedTask.getName() != null) {
			task.setName(updatedTask.getName());
		}
		
		if(updatedTask.getTask() != null) {
			task.setTask(updatedTask.getTask());
		}
		
		if(updatedTask.getIsDone() != null) {
			task.setIsDone(updatedTask.getIsDone());
		}
		
		if(updatedTask.getWillExpiry() != null) {
			task.setWillExpiry(updatedTask.getWillExpiry());
		}
		
		taskRepository.save(task);
		
		return task;
	}
	
	public void deleteTask(Long id) {
		taskRepository.deleteById(id);
	}
}
