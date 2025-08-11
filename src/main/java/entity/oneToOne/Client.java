package entity.oneToOne;

import jakarta.persistence.*;
import lombok.*;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/11/2025 11:23 AM
 * Project: Hibernate-MVN
 * --------------------------------------------
 **/

@Entity
@Table(name = "client")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    // PERSIST - save
    // REMOVE - delete
    // MERGE - update
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pass_id")
    private Passport passport;
}

// Owning side - have foreign key