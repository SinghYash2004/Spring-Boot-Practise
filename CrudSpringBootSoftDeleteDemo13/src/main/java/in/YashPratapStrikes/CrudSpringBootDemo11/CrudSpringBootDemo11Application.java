package in.YashPratapStrikes.CrudSpringBootDemo11;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class CrudSpringBootDemo11Application {

	public static void main(String[] args) {
		SpringApplication.run(CrudSpringBootDemo11Application.class, args);

		System.out.println("Student CRUD Project Demo Started!");
	}

}
