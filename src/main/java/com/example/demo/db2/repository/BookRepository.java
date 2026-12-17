package com.example.demo.db2.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.db2.entities.Order;

@Repository
public interface BookRepository extends CrudRepository<Order, Integer> {

}
