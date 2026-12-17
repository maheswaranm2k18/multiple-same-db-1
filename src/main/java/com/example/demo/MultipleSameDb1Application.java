package com.example.demo;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import com.example.demo.db1.entities.UserEntity;
import com.example.demo.db1.repository.UserRepository;
import com.example.demo.db2.entities.Order;
import com.example.demo.db2.repository.BookRepository;

@SpringBootApplication
@ComponentScan({"com.example.demo.db1.entities", "com.example.demo.db2.entities"})
public class MultipleSameDb1Application implements CommandLineRunner {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private BookRepository bookRepository;

	public static void main(String[] args) {
		SpringApplication.run(MultipleSameDb1Application.class, args);
		System.out.println("Application started successfully !...");
	}
	
	// after main() run method get called automatically
		@Override
		public void run(String... args) throws Exception {
			// TODO Auto-generated method stub
			UserEntity user = new UserEntity(1, "laptop", 100000);
			userRepository.save(user);
			
			Order order = new Order(101, "NCO", LocalDate.now());
			bookRepository.save(order);
		}

}
