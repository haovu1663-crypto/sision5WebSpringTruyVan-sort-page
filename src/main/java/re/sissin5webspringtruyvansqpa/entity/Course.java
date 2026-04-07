package re.sissin5webspringtruyvansqpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;
    @Column(length=100,nullable=false)
    private  String title  ;
    @Column(length=100,nullable=false)
    private String strat;

    @ManyToOne
    @JoinColumn(name="instruct_id")
    private Instructor instructor;
}
