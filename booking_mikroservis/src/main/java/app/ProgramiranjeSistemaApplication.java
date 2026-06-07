package app;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfigurationPackage;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableFeignClients(basePackages = {"application.client", "infrastructure.config"})
@SpringBootApplication(scanBasePackages = {"api", "application", "domain", "infrastructure", "app"})
@AutoConfigurationPackage(basePackages = {"api", "application", "domain", "infrastructure"})
@EnableJpaRepositories(basePackages = "infrastructure.repositories.spring")
public class ProgramiranjeSistemaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProgramiranjeSistemaApplication.class, args);
    }
}
