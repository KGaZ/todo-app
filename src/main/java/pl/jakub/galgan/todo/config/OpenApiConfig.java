package pl.jakub.galgan.todo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI todoApiConfiguration() {
        return new OpenAPI()
                .info(new Info()
                        .title("TODO API")
                        .version("1.0")// @TODO
                        .contact(new Contact()
                                .name("Jakub Gałgan")
                                .email("jakgal9@st.amu.edu.pl")));
    }

}
