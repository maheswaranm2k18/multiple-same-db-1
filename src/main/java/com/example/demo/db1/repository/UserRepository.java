package com.example.demo.db1.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.db1.entities.UserEntity;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Integer>{

}
