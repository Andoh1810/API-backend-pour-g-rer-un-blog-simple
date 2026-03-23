// package com.example.gestion_blog.config;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;

// import io.swagger.v3.oas.models.OpenAPI;
// import io.swagger.v3.oas.models.info.Contact;
// import io.swagger.v3.oas.models.info.Info;

// @Configuration
// public class SwaggerConfig {

//     @Bean //Pour dire que cet objet doit être géré par spring boot
//     public OpenAPI customOpenAPI(){
//         return new OpenAPI()
//             .info(new Info()
//                 .title("API simple de gestion de blog")
//                 .description("Application de gestion de blog, tp inf222")
//                 .version("1.0.0")
//                 .contact(new Contact()
//                     .name("Andoh Essimbi Jean-François")
//                     .email("andohjeanfrancois7@gmail.com")
//                 ));
//     }
// }