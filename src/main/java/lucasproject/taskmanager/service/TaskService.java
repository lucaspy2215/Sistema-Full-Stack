package lucasproject.taskmanager.service;

import lucasproject.taskmanager.model.Task;
import lucasproject.taskmanager.model.Task.Status;
import lucasproject.taskmanager.model.User;
import lucasproject.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Task create(Task task, User user) {
        task.setUser(user);
        return taskRepository.save(task);
    }

    public List<Task> findAll(User user) {
        return taskRepository.findByUser(user);
    }

    public List<Task> findByStatus(User user, Status status) {
        return taskRepository.findByUserAndStatus(user, status);
    }

    public Task findById(Long id, User user) {
        return taskRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));
    }

    public Task update(Long id, Task updatedTask, User user) {
        Task task = findById(id, user);
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());
        task.setPriority(updatedTask.getPriority());
        task.setDueDate(updatedTask.getDueDate());
        return taskRepository.save(task);
    }

    public void delete(Long id, User user) {
        Task task = findById(id, user);
        taskRepository.delete(task);
    }
}