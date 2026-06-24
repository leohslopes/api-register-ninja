package com.leonardo.apiregisterninja;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class ApiRegisterNinjaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiRegisterNinjaApplication.class, args);

    }

}
