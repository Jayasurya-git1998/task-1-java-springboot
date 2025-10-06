package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
  private final TaskRepository repo;
  public TaskService(TaskRepository repo) { this.repo = repo; }

  public List<Task> list() { return repo.findAll(); }
  public Task create(Task t) { t.setCreatedAt(Instant.now()); return repo.save(t); }
  public Optional<Task> get(String id) { return repo.findById(id); }
  public Task update(Task t) { return repo.save(t); }
  public void delete(String id) { repo.deleteById(id); }
}
