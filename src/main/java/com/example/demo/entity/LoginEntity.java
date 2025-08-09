package com.example.demo.entity;

import org.seasar.doma.Entity;
import org.seasar.doma.Id;

import lombok.Data;

@Entity
@Data
public class LoginEntity {

	@Id
	public Integer id;

	public String username;

	public String password;
	
	public Integer role;
}
