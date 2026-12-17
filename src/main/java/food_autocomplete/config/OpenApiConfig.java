package food_autocomplete.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI movieDayOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("MovieDay API")
                        .description("電影訂票與會員管理系統 RESTful API 文件")
                        .version("1.0.0"));
    }
}