package lucasproject.taskmanager.repository;

import lucasproject.taskmanager.model.Task;
import lucasproject.taskmanager.model.Task.Status;
import lucasproject.taskmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
    List<Task> findByUserAndStatus(User user, Status status);
    Optional<Task> findByIdAndUser(Long id, User user);
}