package org.example.practicamongodb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class PracticaMongoDbApplication {

    public static void main(String[] args) {
        SpringApplication.run(PracticaMongoDbApplication.class, args);
    }

}
