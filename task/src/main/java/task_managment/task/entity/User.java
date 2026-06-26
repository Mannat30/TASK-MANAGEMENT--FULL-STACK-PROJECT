package task_managment.task.entity;

import jakarta.persistence.*;
import lombok.*;
 import task_managment.task.Enum.Role;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="user")
public class User {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique=true, nullable=false)
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;

}
