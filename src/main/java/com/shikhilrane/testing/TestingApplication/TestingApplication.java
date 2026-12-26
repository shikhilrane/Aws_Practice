package com.shikhilrane.testing.TestingApplication;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TestingApplication implements CommandLineRunner {

    @Value("${my.variable}")
    private String myVariable;

	public static void main(String[] args) {
		SpringApplication.run(TestingApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {

        System.out.println(myVariable);

    }

}
