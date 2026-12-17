package daily.day28;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByNameContainingIgnoreCase(String name);

    Optional<Student> findByEmail(String email);

    Page<Student> findByCourse_CourseName(String courseName, Pageable pageable);
}
