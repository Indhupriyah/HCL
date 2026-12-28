// Day 32 - JUnit 5 and Mockito examples
// Add JUnit Jupiter and Mockito dependencies to a Maven/Gradle test project.

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class Calculator {
    int add(int first, int second) {
        return first + second;
    }

    int divide(int first, int second) {
        if (second == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        return first / second;
    }
}

class CalculatorTest {
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    @Test
    void addsTwoNumbers() {
        assertEquals(15, calculator.add(10, 5));
    }

    @Test
    void divisionByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(10, 0));
    }

    @ParameterizedTest
    @CsvSource({
        "2, 3, 5",
        "10, 5, 15",
        "-2, 2, 0"
    })
    void addsDifferentInputs(int first, int second, int expected) {
        assertEquals(expected, calculator.add(first, second));
    }
}

// Mockito illustration for a service and repository interaction.
// In a Spring project, these types would normally be in separate source files.

interface StudentRepository {
    String findNameById(int id);
    void save(String studentName);
}

class StudentService {
    private final StudentRepository repository;

    StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    String getStudentName(int id) {
        return repository.findNameById(id);
    }

    void registerStudent(String name) {
        repository.save(name);
    }
}

// Example test (place in StudentServiceTest.java in a real project):
/*
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    @Test
    void returnsNameFromRepository() {
        when(repository.findNameById(1)).thenReturn("Aarav");
        assertEquals("Aarav", service.getStudentName(1));
        verify(repository).findNameById(1);
    }

    @Test
    void capturesSavedStudentName() {
        ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);

        service.registerStudent("Deepa");

        verify(repository).save(captor.capture());
        assertEquals("Deepa", captor.getValue());
    }
}
*/
