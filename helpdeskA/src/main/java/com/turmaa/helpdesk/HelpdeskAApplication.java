package com.turmaa.helpdesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelpdeskAApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelpdeskAApplication.class, args);
	}
	
	public void run(String... args) {
        System.out.println();
        System.out.println("***************************************************");
        System.out.println("* APLICAÇÃO HELP DESK INICIADA COM SUCESSO!       *");
        System.out.println("***************************************************");
    }

}
