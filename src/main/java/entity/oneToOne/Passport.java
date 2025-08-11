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
@Table(name = "passport")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Passport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String passportNumber;

    @OneToOne(mappedBy = "passport")
    private Client client;
}

// Inverse side - send foreign key
