package com.Igor.helpdesk;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelpdeskturmasApplication implements CommandLineRunner{

		
	public static void main(String[] args){
		SpringApplication.run(HelpdeskturmasApplication.class, args);
    }

	@Override
    public void run(String... args) {
        System.out.println();
        System.out.println("***************************************************");
        System.out.println("* APLICAÇÃO HELP DESK INICIADA COM SUCESSO!       *");
        System.out.println("***************************************************");
    }
	
}


