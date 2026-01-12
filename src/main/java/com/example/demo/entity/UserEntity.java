package com.example.demo.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "user_details")
public class UserEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Getter
	@Setter
	private int id;
	@Getter
	@Setter
	private String name;

	@Getter
	@Setter
	private String mobile;

	@Getter
	@Setter
	private String email;

	@Getter
	@Setter
	private String password;

	@Getter
	@Setter
	private String gender;

	@Getter
	@Setter
	private int age;

	@Getter
	@Setter
	private Date createdDate;
	
	@Getter
	@Setter
	private String createdBy;
	

	@Getter
	@Setter
	private String Role = "USER";

}
