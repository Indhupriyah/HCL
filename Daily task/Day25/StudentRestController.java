package daily.day25;

import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(
        value = "/api/students",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class StudentRestController {

    // Simple response DTO for this controller example.
    public record StudentResponse(Long id, String name, String department) {}

    // Request DTO.
    public record StudentRequest(String name, String department) {}

    @GetMapping
    public List<StudentResponse> getStudents(
            @RequestParam(required = false) String department) {
        // Example data; a service and repository would supply real records.
        List<StudentResponse> students = List.of(
                new StudentResponse(1L, "Aarav Kumar", "CSE"),
                new StudentResponse(2L, "Deepa S", "ECE")
        );

        if (department == null || department.isBlank()) {
            return students;
        }

        return students.stream()
                .filter(student -> student.department()
                        .equalsIgnoreCase(department))
                .toList();
    }

    @GetMapping("/{id}")
    public StudentResponse getStudent(@PathVariable Long id) {
        return new StudentResponse(id, "Aarav Kumar", "CSE");
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse createStudent(
            @RequestBody StudentRequest request) {
        return new StudentResponse(
                3L, request.name(), request.department()
        );
    }
}
