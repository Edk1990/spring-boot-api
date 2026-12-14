package com.edk1990.tasks.task;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatusOrderByIdAsc(TaskStatus status);

    List<Task> findAllByOrderByIdAsc();
}
