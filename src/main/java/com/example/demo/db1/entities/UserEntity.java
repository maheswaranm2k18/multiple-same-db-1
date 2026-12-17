package com.example.demo.db1.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "UserEntity")
public class UserEntity {
	
	@Id
	private int id;
	
	private String name;
	
	private double price;

	public UserEntity(int id, String name, double price) {
//		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public UserEntity() {
//		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
