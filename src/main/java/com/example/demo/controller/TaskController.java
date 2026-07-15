package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.service.TaskService;

@Controller
@RequestMapping("/show")
public class TaskController {

	private final TaskService service;

	public TaskController(TaskService service) {
		this.service = service;
	}

	@GetMapping
	public String index(Model model) {

		model.addAttribute("tasks", service.findAll());
		return "index";
	}

	@PostMapping("/add")
	public String add(String title, RedirectAttributes ra) {

		service.add(title, ra);
		return "redirect:/show";
	}

	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {

		service.delete(id);
		return "redirect:/show";
	}

	@PostMapping("/completed/{id}")
	public String completed(@PathVariable Long id) {

		service.completed(id);
		return "redirect:/show";
	}

	@PostMapping("/redo/{id}")
	public String redo(@PathVariable Long id) {

		service.redo(id);
		return "redirect:/show";
	}
}
