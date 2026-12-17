# Day 23 - Spring Core Concepts and Spring Boot Fundamentals

## Topics Covered

### Spring Core
- Inversion of Control (IoC)
- Dependency Injection (DI)
- Spring beans
- Bean scopes
- Bean lifecycle
- Annotations vs Java configuration

### Spring Boot
- Auto-configuration
- Starter dependencies
- Standard project structure
- application.properties and YAML
- Spring profiles

## What I Learned

### IoC and Dependency Injection

In a normal Java program, a class may create the objects it needs. With Spring IoC, the Spring container creates and manages objects called beans.

Dependency Injection means Spring provides the required object to another class instead of that class creating it directly. Constructor injection makes dependencies clear and is easy to test.

### Beans and Scopes

A bean is an object managed by the Spring container.

- **singleton:** One bean instance per Spring container (default).
- **prototype:** A new instance is created whenever the bean is requested.
- **request:** One instance for each HTTP request in a web application.
- **session:** One instance for each HTTP session.

### Bean Lifecycle

A simplified lifecycle is: Spring creates the bean, injects its dependencies, runs initialization callbacks, uses the bean, and runs destruction callbacks when the context is closed. Destruction callbacks are not guaranteed for prototype-scoped beans.

### Annotations and Configuration

- `@Component`, `@Service`, and `@Repository` allow component scanning to register classes as beans.
- `@Configuration` marks a Java configuration class.
- `@Bean` registers the object returned by a configuration method.
- `@Autowired` can inject a dependency; constructor injection is generally preferred.

### Spring Boot Fundamentals

Spring Boot auto-configuration configures common components based on the dependencies and settings available in the project. Starter dependencies group commonly used libraries, such as `spring-boot-starter-web`.

A typical project separates controller, service, repository, entity and DTO packages.

### Properties, YAML and Profiles

Settings can be stored in `application.properties` or `application.yml`. Profiles allow different settings for environments such as development and testing.

Example:

```properties
spring.application.name=student-api
server.port=8080
spring.profiles.active=dev
```

Example YAML:

```yaml
spring:
  application:
    name: student-api
server:
  port: 8080
```

A profile-specific file can be named `application-dev.properties`.

## Practical File

- `SpringCoreDemo.java` shows constructor injection, a component bean, bean scope, and Java-based configuration.

## Conclusion

I learned how Spring manages objects through its IoC container and how Spring Boot reduces setup work using auto-configuration, starters and environment-specific configuration.
