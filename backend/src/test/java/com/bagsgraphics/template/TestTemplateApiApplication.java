package com.bagsgraphics.template;

import org.springframework.boot.SpringApplication;

/** Run the API locally against a throwaway Postgres container: ./mvnw spring-boot:test-run */
public class TestTemplateApiApplication {

    public static void main(String[] args) {
        SpringApplication.from(TemplateApiApplication::main).with(TestcontainersConfiguration.class).run(args);
    }
}
