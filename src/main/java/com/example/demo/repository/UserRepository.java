package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.UserEntity;
@Repository
@EnableJpaRepositories
public interface UserRepository extends JpaRepository<UserEntity, Integer>{

	UserEntity findByMobile(String mobile);

}
