package com.javatechie.spring_transaction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class SpringTransactionApplication {

	public static void main(String[] args) {
		TimeZone.setDefault(
				TimeZone.getTimeZone("Asia/Ho_Chi_Minh")
		);
		SpringApplication.run(SpringTransactionApplication.class, args);
	}

}
