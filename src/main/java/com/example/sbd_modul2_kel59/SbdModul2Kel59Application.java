package com.example.sbd_modul2_kel59;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.*")
public class SbdModul2Kel59Application {

	public static void main(String[] args) {
		SpringApplication.run(SbdModul2Kel59Application.class, args);
	}
}
