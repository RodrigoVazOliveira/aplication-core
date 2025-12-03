package dev.rodrigovaz.appplication_core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.hateoas.config.EnableHypermediaSupport;

@SpringBootApplication
@EnableHypermediaSupport(
        type = EnableHypermediaSupport.HypermediaType.HAL
)
public class AppplicationCoreApplication {

	static void main(String[] args) {
		SpringApplication.run(AppplicationCoreApplication.class, args);
	}

}
