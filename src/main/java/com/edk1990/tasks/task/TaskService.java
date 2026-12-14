package com.edk1990.tasks.task;

import com.edk1990.tasks.common.NotFoundException;
import com.edk1990.tasks.task.TaskDtos.TaskRequest;
import com.edk1990.tasks.task.TaskDtos.TaskResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskResponse> list(TaskStatus status) {
        var tasks = status == null
                ? repository.findAllByOrderByIdAsc()
                : repository.findByStatusOrderByIdAsc(status);
        return tasks.stream().map(TaskResponse::from).toList();
    }

    public TaskResponse get(Long id) {
        return TaskResponse.from(find(id));
    }

    @Transactional
    public TaskResponse create(TaskRequest request) {
        var task = new Task(request.title().strip(), request.description(), request.status());
        return TaskResponse.from(repository.save(task));
    }

    @Transactional
    public TaskResponse update(Long id, TaskRequest request) {
        var task = find(id);
        task.update(request.title().strip(), request.description(), request.status());
        return TaskResponse.from(repository.saveAndFlush(task));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(find(id));
    }

    private Task find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tarefa " + id + " não encontrada"));
    }
}
