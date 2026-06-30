package pe.upn.spswagger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpswApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpswApplication.class, args);

		System.out.println("====================================================");
		System.out.println(" API REST - Gestión de Estudiantes (spsw)");
		System.out.println(" Integrantes del equipo:");
		System.out.println(" - Standy Omar Alexander Cerna Sanchez");
		System.out.println(" - Diego Yerson Alva Alvarez");
		System.out.println("====================================================");
	}

}