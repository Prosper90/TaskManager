package com.tasking.management.model;

import java.time.LocalDate;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Task {

	@Id
	@GeneratedValue
	private Long id;
	
	@Column(nullable = false)
	private String name;
	
	private String task;
	
	@ColumnDefault("false")
	private Boolean isDone;
	
	private LocalDate willExpire;
	
	// Learnt the hard way, that JPA entities needs this to make instances of these entity classes
	public Task() {
		
	}
	
	public Task(Long id, String name, String task, Boolean done, LocalDate expiry) {
		this.id = id;
		this.name = name;
		this.task = task;
		this.isDone = done;
		this.willExpire = expiry;
	}
	
	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getTask() {
		return task;
	}
	
   public Boolean getIsDone() {
	   return isDone;
   }
   
   public LocalDate getWillExpiry() {
	   return willExpire;
   }
   
   
	public void setName(String name) {
		this.name = name;
	}

	public void setTask(String task) {
		this.task = task;
	}
	
   
   public void setIsDone(Boolean isDone) {
	   this.isDone = isDone;
   }
   
   public void setWillExpiry(LocalDate willExpire) {
	    this.willExpire = willExpire;
   }
}
