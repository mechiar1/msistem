package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.form.AtlasForm;
import com.example.demo.service.AtlasService;



@Controller
public class AtlasController {
	@Autowired
	AtlasService atlasService;
	
	// 初期画面を表示する
	@GetMapping("/")
	public String atlas(HttpSession session, Model model) {
		AtlasForm atlasForm = atlasService.atlasShokigamenService(session);
		model.addAttribute("atlasForm", atlasForm);
		return "atlas";
	}
	
	@PostMapping("/submit")
	public String atlasSubmit(@ModelAttribute HttpSession session, AtlasForm form, Model model) {
		AtlasForm atlasForm = atlasService.atlasTouroku(session, form);
		model.addAttribute("atlasForm", atlasForm);
		return "atlas";
	}

}
