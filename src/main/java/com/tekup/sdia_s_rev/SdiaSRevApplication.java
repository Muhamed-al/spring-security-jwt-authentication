package com.tekup.sdia_s_rev;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;

//@SpringBootApplication
@Configuration
@ComponentScan
@EnableAutoConfiguration
public class SdiaSRevApplication {

	public static void main(String[] args) {
		SpringApplication.run(SdiaSRevApplication.class, args);
	}

}
