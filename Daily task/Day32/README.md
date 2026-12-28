# Day 32 - Backend Testing: JUnit 5 and Mockito

**Date:** 22.12.2026

## Topics Covered
- JUnit 5 test structure and assertions
- Lifecycle annotations: `@BeforeEach`, `@AfterEach`, `@BeforeAll`, and `@AfterAll`
- Parameterized tests
- Mockito mocks and stubbing
- Behavior verification and argument captors

## 1. JUnit 5
JUnit 5 is a Java testing framework used to write and run automated unit tests. A test method is commonly marked with `@Test`.

Common assertions:
- `assertEquals(expected, actual)`: checks equality.
- `assertTrue(condition)`: checks that a condition is true.
- `assertFalse(condition)`: checks that a condition is false.
- `assertThrows(Exception.class, executable)`: checks that code throws an expected exception.

## 2. Test Lifecycle
- `@BeforeEach`: runs before every test method.
- `@AfterEach`: runs after every test method.
- `@BeforeAll`: runs once before all tests; normally used on a static method.
- `@AfterAll`: runs once after all tests; normally used on a static method.

## 3. Parameterized Tests
Parameterized tests run the same test with multiple inputs. JUnit 5 provides `@ParameterizedTest` and sources such as `@ValueSource`, `@CsvSource`, and `@MethodSource`.

## 4. Mockito
Mockito helps test a class without calling its real dependencies.
- Mock: a simulated dependency created with `@Mock` or `mock()`.
- Stubbing: defining a mock's response with `when(...).thenReturn(...)`.
- Verification: checking that a method was called with `verify(...)`.
- ArgumentCaptor: capturing a method argument to inspect what was passed.

## 5. Practical Exercise
1. Write unit tests for a small calculation or service method.
2. Use lifecycle annotations to prepare and clean test data.
3. Test multiple input values with a parameterized test.
4. Mock a repository dependency and stub its response.
5. Verify that the service called the repository correctly.
6. Capture a saved object and inspect its values.

## 6. Key Learning
- Unit tests check small pieces of application behavior independently.
- Assertions make expected behavior explicit.
- Parameterized tests reduce repeated test code.
- Mockito isolates a class from external dependencies.
- Verification checks interactions, not only returned values.

## Conclusion
I learned how to structure JUnit 5 tests, use lifecycle and parameterized-test annotations, and use Mockito for mocking, stubbing, verification, and argument capturing.
