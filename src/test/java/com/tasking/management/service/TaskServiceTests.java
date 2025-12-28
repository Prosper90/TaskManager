package com.tasking.management.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.tasking.management.model.Task;
import com.tasking.management.repository.TaskRepository;


@ExtendWith(MockitoExtension.class)
public class TaskServiceTests {

	@Mock
	private TaskRepository taskRepository;
	
	@InjectMocks
	private TaskService taskService;
	
	@Test
	void shouldReturnSuccessfullTaskCreation() {
		
		LocalDate expiryDate = LocalDate.now();
		Task newTask = new Task(1L, "NewTask", "We are testing creating a new task", false, expiryDate);
		
		when(taskRepository.save(newTask)).thenReturn(newTask);
		
		Task result = taskService.createATask(newTask);
		
		assertEquals("NewTask", result.getName());
		verify(taskRepository).save(newTask);
	}
	
	@Test
	void shouldReturnASingleTaskWhenFoundById() {

		LocalDate expiryDate = LocalDate.now();
		Task mockTask = new Task(1L, "Tests", "Make sure to write tests", false, expiryDate);
		
		when(taskRepository.findById(1L)).thenReturn(Optional.of(mockTask));
		
		Task result = taskService.getAtask(1L);
		
		assertEquals("Tests", result.getName());
		verify(taskRepository).findById(1L);
	}
	
	
	@Test
    void deletingATask() {
		LocalDate expiryDate = LocalDate.now();
	   Task mockTask = new Task(1L, "TaskToDelete", "Just experimenting", false, expiryDate);
	   
	   taskService.deleteTask(1L);
	   
	   verify(taskRepository).deleteById(1L);
   }
	
	
	void shouldUpdateTaskSuccessfully() {
		
		LocalDate expiryDate = LocalDate.now();
		Task mockTask = new Task(1L, "TasktoUpdate", "We are updating this guy", false, expiryDate);
		Task updatedTask = new Task(1L, "TaskUpdated", "We have updated this task", true, expiryDate);
		
		when(taskRepository.findById(1L)).thenReturn(Optional.of(mockTask));
		when(taskRepository.save(mockTask)).thenReturn(mockTask);
		
		Task resultTask = taskService.updateTask(1L, updatedTask);
		
		assertEquals("TaskUpdated", resultTask.getName());
		assertEquals(true, resultTask.getIsDone());
		
		verify(taskRepository).findById(1L);
		verify(taskRepository).save(mockTask);
	}
}
