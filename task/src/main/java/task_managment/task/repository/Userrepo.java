package task_managment.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import task_managment.task.entity.User;

import java.util.Optional;

public interface Userrepo extends JpaRepository<User,Long> {
    Optional<User> findByemail(String email);
    boolean existByEmail(String email);

}
