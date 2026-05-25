package com.ShekharFirstProj.ShekharP1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShekharP1Application implements CommandLineRunner {

// In Java It is easy bro you only Need *(Autowired Annotation ) Which Tell Spring IOC container that
	// if there is object is exist just Register in the container
	@Autowired
	PaymentBean paymentBean;
	public static void main(String[] args) {

		SpringApplication.run(ShekharP1Application.class, args);
//		Payment payment=new Payment(); //  obj Of Payment class \
//		payment.PaymentMessage();
		// New way for making obj via spring framework
	}


// This implement CommandLineRunner will call run method (When All the Beans and Intialization are done )

	// 	 It runs all the command Line Runner }
	@Override
	// This method Run onces after the topcat server starts 
	public void run(String... args) throws Exception {
// First Command Line Runner
		paymentBean.GetPaymentDetail();
	}
}
