package tz.org.tirdo.zulfa1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Zulfa1Application {

	public static void main(String[] args) {
		SpringApplication.run(Zulfa1Application.class, args);

	}

@GetMapping
public String helloWorld(){
    return "Hello World";
}
}
