package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.service.BulkInsertService;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

	 private final BulkInsertService bulkInsertService;

	    public DemoApplication(BulkInsertService bulkCopyService) {
	        this.bulkInsertService = bulkCopyService;
	    }

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		 long start = System.currentTimeMillis();
	        bulkInsertService.runInsert();
	        long ms = System.currentTimeMillis() - start;
	        System.out.printf("Finished in %.2f seconds%n", ms / 1000.0);
	    
		
	}
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
