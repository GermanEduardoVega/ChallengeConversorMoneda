package com.conversorDeMonedas.proyecto_Challenge;

import com.conversorDeMonedas.proyecto_Challenge.Principal.Menu;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProyectoChallengeApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ProyectoChallengeApplication.class, args);
	}



	@Override
	public void run(String... args) throws Exception {
		Menu main = new Menu();
		main.ejecutar();
	}
}
