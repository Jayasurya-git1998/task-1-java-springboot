package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.TaskService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {
  private final TaskService service;
  private final SimpMessagingTemplate messaging;

  public TaskController(TaskService service, SimpMessagingTemplate messaging) {
    this.service = service;
    this.messaging = messaging;
  }

  @GetMapping
  public List<Task> list() { return service.list(); }

  @PostMapping
  public Task create(@RequestBody Task t) {
    Task created = service.create(t);
    messaging.convertAndSend("/topic/tasks", created);
    return created;
  }

  @PutMapping("/{id}")
  public Task update(@PathVariable String id, @RequestBody Task t) {
    t.setId(id);
    Task updated = service.update(t);
    messaging.convertAndSend("/topic/tasks", updated);
    return updated;
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable String id) {
    service.delete(id);
    messaging.convertAndSend("/topic/tasks/delete", id);
  }
}
