package com.tasking.management.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.tasking.management.model.Task;


public interface TaskRepository extends JpaRepository<Task, Long> {

}
