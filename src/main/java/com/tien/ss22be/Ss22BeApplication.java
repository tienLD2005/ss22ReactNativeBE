package com.tien.ss22be;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class Ss22BeApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(Ss22BeApplication.class);
		app.setDefaultProperties(java.util.Map.of(
				"server.address", "192.168.1.206", // IP máy bạn
				"server.port", "8080"              // Cổng bạn muốn chạy (có thể đổi)
		));
		app.run(args);
	}

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
		return builder.sources(Ss22BeApplication.class);
	}
}
