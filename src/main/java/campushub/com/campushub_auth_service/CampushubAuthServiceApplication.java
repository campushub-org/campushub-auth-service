package campushub.com.campushub_auth_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients

public class CampushubAuthServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CampushubAuthServiceApplication.class, args);
	}

}
