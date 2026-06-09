package com.alight.microservice.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication(exclude={MongoAutoConfiguration.class, MongoDataAutoConfiguration.class})
@ComponentScan("com.alight.microservice")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = { "com.alight.hwsip","com.alight.microservice.application.feign"})
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
}