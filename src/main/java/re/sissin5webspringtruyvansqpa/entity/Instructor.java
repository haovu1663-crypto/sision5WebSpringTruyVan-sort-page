package re.sissin5webspringtruyvansqpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 100 ,nullable = false)
    private String name ;
    @Column(length = 100,nullable = false)
    private String email;

    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;
}
