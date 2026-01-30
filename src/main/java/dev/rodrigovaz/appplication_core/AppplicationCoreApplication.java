package dev.rodrigovaz.appplication_core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.hateoas.config.EnableHypermediaSupport;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

/**
 * Executor do microservico
 */
@SpringBootApplication
@EnableHypermediaSupport(
        type = EnableHypermediaSupport.HypermediaType.HAL
)
@EnableWebSecurity
public class AppplicationCoreApplication {

    /**
     * Executor do sistema
     *
     * @param args
     */
	static void main(String[] args) {
		SpringApplication.run(AppplicationCoreApplication.class, args);
	}

}
