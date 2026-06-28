package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication // ← カッコの中身を消して、これだけにする
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
    // 起動が完了した直後に、自動でこの中身が実行される仕掛け（Runner）
    @Bean
    public CommandLineRunner demoRunner() {
        return args -> {
            System.out.println("\n=================================================");
            System.out.println("🚀 Spring Boot 起動完了！");
            System.out.println("👉 保存テスト： http://localhost:8080/");
            System.out.println("h2DB :  http://localhost:8080/h2-console");

            System.out.println("=================================================\n");
        };
    }


}