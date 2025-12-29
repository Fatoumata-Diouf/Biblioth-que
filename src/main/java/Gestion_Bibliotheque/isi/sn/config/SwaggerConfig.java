package Gestion_Bibliotheque.isi.sn.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Bibliothèque Universitaire")
                        .description("Liste des API de notre bibliothéque universitaire")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Fatoumata Diouf")
                                .email("fatoumatadioufkm@groupeisi.com"))
                );
    }
}
