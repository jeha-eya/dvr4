package com.eya.student;

import com.eya.student.entities.Student;
import com.eya.student.repos.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@EnableFeignClients
@SpringBootApplication
public class StudentApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner( StudentRepository studentRepository) {
        return args -> {
            studentRepository.save(Student.builder()
                    .firstName("eya")
                    .lastName("jeha")
                    .STUDclass("DSI")
                    .depcode("IT")
                    .build());

        };
    }
    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }


}
