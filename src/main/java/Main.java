package main.java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"main.java", "Resources", "functionality"})
@EntityScan("main.java.dataBase")
@EnableJpaRepositories("dataBase")
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}