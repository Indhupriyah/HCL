package daily.day23;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

// A dependency managed by the Spring container.
@Component
class MessageService {
    public String getMessage() {
        return "Hello from a Spring-managed bean!";
    }
}

// Constructor injection: Spring supplies MessageService.
@Component
class MessagePrinter {
    private final MessageService messageService;

    @Autowired
    public MessagePrinter(MessageService messageService) {
        this.messageService = messageService;
    }

    public void printMessage() {
        System.out.println(messageService.getMessage());
    }
}

// Java-based configuration using @Bean.
@Configuration
class AppConfig {
    @Bean
    @Scope("prototype")
    public StringBuilder messageBuilder() {
        return new StringBuilder("Created using a @Bean method");
    }
}

public class SpringCoreDemo {
    public static void main(String[] args) {
        try (var context =
                     new AnnotationConfigApplicationContext(
                             "daily.day23")) {

            context.getBean(MessagePrinter.class).printMessage();

            StringBuilder first = context.getBean(StringBuilder.class);
            StringBuilder second = context.getBean(StringBuilder.class);

            System.out.println(first);
            System.out.println("Prototype creates separate objects: "
                    + (first != second));
        }
    }
}
