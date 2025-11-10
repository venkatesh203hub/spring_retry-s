package com.spring.retrys;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class RetrysApplication /*implements CommandLineRunner*/{
	
//	@Autowired
//    private FlowService flowService;

	public static void main(String[] args) {
		SpringApplication.run(RetrysApplication.class, args);
	}

//	@Override
//	public void run(String... args) throws Exception {
//		 flowService.runFlow("CUST001");
//	}

}
