package org.example.backendfitness;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;


@SpringBootApplication
@RestController
public class BackendfitnessApplication  {



    public static void main(String[] args) {
        SpringApplication.run(BackendfitnessApplication.class, args);
    }
}