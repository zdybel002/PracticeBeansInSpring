package com.javastart.helloworld.springbeans;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("classpath:applicaton-context.xml")
public class SpringBeansApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBeansApplication.class, args);
    }

}
