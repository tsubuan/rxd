package com.tsubuan.rxd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableCaching
public class RxdApplication {

	public static void main(String[] args) {
		SpringApplication.run(RxdApplication.class, args);
	}
}
