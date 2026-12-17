package daily.day27;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String courseName;

    protected Course() {
    }

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public Long getId() { return id; }
    public String getCourseName() { return courseName; }
}
