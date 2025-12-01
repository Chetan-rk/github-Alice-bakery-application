package com.example.CakeBaker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CakeBakerApplication implements CommandLineRunner {
     @Autowired
     @Qualifier("bake")
     CakeBaker baker;



	public static void main(String[] args) {
		SpringApplication.run(CakeBakerApplication.class, args);
	}


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Cake baking started now");
        baker.BakeCake();
    }
}
