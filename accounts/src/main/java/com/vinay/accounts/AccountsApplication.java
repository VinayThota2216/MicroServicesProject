package com.vinay.accounts;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@ConfigurationPropertiesScan
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "REST Api's for Accounts in Vinay's Bank",
				description = "REST APIs for managing customer accounts in Vinay's Bank.",
				version = "v1",
				contact = @Contact(
						name = "Thota Vinay",
						email = "vinaythota543@gmail.com",
						url = "https://www.vinay.accounts.com"
				),
				license = @License(
						name = "Apache License, Version 2.0",
						url = "https://www.apache.org/licenses/LICENSE-2.0"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "Detailed API documentation for Vinay's Bank Accounts REST APIs.",
				url = "https://www.vinay.accounts.com/api-docs"
		)
)

public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
