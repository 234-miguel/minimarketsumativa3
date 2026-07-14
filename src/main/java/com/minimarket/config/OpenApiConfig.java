package com.minimarket.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI inventarioOpenApi(){
        return new OpenAPI().info(new Info()
                .title("inventario API")
                .version("1.0.0")
                .description("Micro servicio de inventario con documkentaxciion OPENAPI Y HATEOAS")
                .contact(new Contact().name("Miguel Giraldo").email("mig.giraldo@duocuc.cl"))

        );
    }

}
