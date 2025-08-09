package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.form.LoginForm;
import com.example.demo.service.LoginService;



@Controller
public class LoginController {
	@Autowired
	LoginService loginService;
	
	// ログイン画面を表示する
	@GetMapping("/login")
	public String login(Model model) {
		model.addAttribute("loginForm", new LoginForm());
		return "login";
	}
	
	@PostMapping("/loginSubmit")
	public String loginSubmit(@ModelAttribute LoginForm loginForm, Model model) {
		if(loginService.login(loginForm.getLoginId(), loginForm.getLoginPassword())) {
			return "top";
		}
		else{
			return "login";
		}
	}

}
