package task_managment.task.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import task_managment.task.Enum.Status;
import task_managment.task.Enum.Priority;

@Entity
@Table(name="task")
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Setter
@Getter
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String task;
    private
    String description;
    @Enumerated(EnumType.STRING)
    private Status status;
    @Enumerated(EnumType.STRING)
    private Priority priority;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

}
