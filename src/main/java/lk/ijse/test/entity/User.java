package lk.ijse.test.entity;

import jakarta.persistence.*;
import lk.ijse.test.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long user_id;
    private String name;
    @Enumerated(EnumType.STRING)
    private UserRole role;


}
