package pe.edu.galaxy.training.java.rest.approductov1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.scheduling.annotation.EnableAsync;


@EnableAsync // 👈 2. Habilitar ejecución asíncrona a nivel global
@SpringBootApplication(/*exclude = {DataSourceAutoConfiguration.class}*/)
public class ApProductoV1Application {

	public static void main(String[] args) {
		SpringApplication.run(ApProductoV1Application.class, args);
	}

}
