package tech.mayanktiwari.upchaar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class UpchaarApplication {

    public static void main(String[] args) {
        SpringApplication.run(UpchaarApplication.class, args);
    }

}
