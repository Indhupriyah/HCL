package daily.day26;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI studentApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student REST API")
                        .version("1.0")
                        .description("API for managing student records"));
    }
}
