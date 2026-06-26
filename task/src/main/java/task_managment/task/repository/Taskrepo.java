package task_managment.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import task_managment.task.entity.Task;
import task_managment.task.entity.User;

import java.util.Optional;

public interface Taskrepo extends JpaRepository<Task, Long> {
    Optional<Task> findByUser(User user);
}
