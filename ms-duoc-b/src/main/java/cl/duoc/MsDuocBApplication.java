package cl.duoc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsDuocBApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsDuocBApplication.class, args);
	}

}
