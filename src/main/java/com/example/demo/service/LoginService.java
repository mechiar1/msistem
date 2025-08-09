package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.LoginDao;
import com.example.demo.entity.LoginEntity;

@Service
public class LoginService {
	
	@Autowired
	LoginDao loginDao;

	public boolean login(String username, String password) {
	    LoginEntity entity = loginDao.findByUsernameAndPassword(username, password);
	    return entity != null;
	}


}
