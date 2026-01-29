package io.github.fcalve4.icm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@SpringBootApplication
public class IcmApplication {

	public static void main(String[] args) {
		SpringApplication.run(IcmApplication.class, args);
	}

}
