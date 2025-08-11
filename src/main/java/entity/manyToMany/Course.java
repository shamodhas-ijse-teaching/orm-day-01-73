package entity.manyToMany;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/11/2025 2:34 PM
 * Project: Hibernate-MVN
 * --------------------------------------------
 **/

@Entity
@Table(name = "courses")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String courseName;

    @ManyToMany
    @JoinTable(
            name = "associate",
            joinColumns = @JoinColumn(name = "course_id"),// this table foreign key column name (Course table)
            inverseJoinColumns = @JoinColumn(name = "student_id") // author table foreign key column name (Student table)
    )
    private List<Student> students;
}
