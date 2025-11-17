package com.scadiva.MyDIApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyDiAppApplication {

	public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(MyDiAppApplication.class, args);

        Dev obj = context.getBean(Dev.class);

        obj.build();
	}

}
