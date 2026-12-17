package com.spring.FirstSpring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.spring.FirstSpring.beans.Users;

@Configuration
public class AppConfigurator {

		@Bean
		@Primary
		public Users objUser() {
			Users objUser = new Users();
			objUser.setUserName("default");
			objUser.setPassword("default@123");
			
			return objUser;
		}
}
