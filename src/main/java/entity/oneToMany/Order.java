package entity.oneToMany;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/11/2025 1:40 PM
 * Project: Hibernate-MVN
 * --------------------------------------------
 **/

@Entity
@Table(name = "orders")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private Date orderDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
// many
// Owning side