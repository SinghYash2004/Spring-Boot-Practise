package com.inYashPratapStrikes.SpringBootCoreDemo9;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootCoreDemo9Application {

	public static void main(String[] args) {
		ApplicationContext context =
				SpringApplication.run(SpringBootCoreDemo9Application.class, args);

		OrderService order = context.getBean(OrderService.class);
		order.placeOrder();

	}

	@Bean
	public UserService getUserServiceBean(){
		return new UserService();
	}

}
