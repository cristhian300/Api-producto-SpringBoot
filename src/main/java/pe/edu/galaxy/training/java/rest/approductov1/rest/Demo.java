package pe.edu.galaxy.training.java.rest.approductov1.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Demo {

	@GetMapping
	public String demo() {
		return "Demo RESTful";
	}

}
