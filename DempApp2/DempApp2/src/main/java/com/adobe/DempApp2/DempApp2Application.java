package com.adobe.DempApp2;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class  DempApp2Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DempApp2Application.class, args);
		Dev obj = context.getBean(Dev.class);
		obj.build();
	}

}
