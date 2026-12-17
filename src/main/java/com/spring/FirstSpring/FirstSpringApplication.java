package com.spring.FirstSpring;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class FirstSpringApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(FirstSpringApplication.class, args);
//		System.out.println("hello world");
	}
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		System.out.println("hello its me !!!");
	} {
		
	}
//	@GetMapping("/hello")
//	public String hello(@RequestParam(defaultValue = "World") String name) {
//		return String.format("Hello %s!",name);
//	}
//	

}