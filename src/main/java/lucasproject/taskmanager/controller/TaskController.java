package lucasproject.taskmanager.controller;

import lucasproject.taskmanager.model.Task;
import lucasproject.taskmanager.model.Task.Status;
import lucasproject.taskmanager.model.User;
import lucasproject.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> create(
            @Valid @RequestBody Task task,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(taskService.create(task, user));
    }

    @GetMapping
    public ResponseEntity<List<Task>> findAll(
            @AuthenticationPrincipal User user,
            @RequestParam(required = false) Status status) {
        if (status != null) {
            return ResponseEntity.ok(taskService.findByStatus(user, status));
        }
        return ResponseEntity.ok(taskService.findAll(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> findById(
            @PathVariable Long id,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(taskService.findById(id, user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> update(
            @PathVariable Long id,
            @Valid @RequestBody Task task,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(taskService.update(id, task, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id,
            @AuthenticationPrincipal User user) {
        taskService.delete(id, user);
        return ResponseEntity.noContent().build();
    }
}