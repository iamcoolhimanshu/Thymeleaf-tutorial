package com.udemy.Thymeleaf.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.udemy.Thymeleaf.model.User;

@Controller
public class UserController {

	// handler method to handle variable-expression request
	@GetMapping("variable-expression")
	public String variableExpression(Model model) {
		User user = new User("Himanshu", "anshu@gmail.com", "ABCd", "Male");
		model.addAttribute("user", user);
		return "variable-expression";
	}

	// handler method to handle selection-experssion request
	// http://localhost:8080/selelction-expression
	@GetMapping("selection-expression")
	public String selectionExpresion(Model model) {
		User user = new User("anshu", "himanshu@gmail.com", "ADMIN", "MALE");
		model.addAttribute("user", user);
		return "selection-expression";
	}

	// handler method to handle message expression request
	// http://localhost:8080/message-expression
	@GetMapping("message-expression")
	public String messageExpression() {
		return "message-expression";
	}

	// handler method to handle link expression
	// http://localhost:8080/Link-expression
	@GetMapping("Link-expression")
	public String LinkExpression(Model model) {
		model.addAttribute("id", 1);
		return "Link-Expression";
	}

	// handler method to handle fragment expression
	@GetMapping("fragment-expression")
	public String fragmentExpression() {
		return "fragment-Expression";
	}

	@GetMapping("/users")
	public String users(Model model) {
		User admin = new User("Admin", "admin@gmail.com", "ADMIN", "MALE");
		User anshu = new User("anshu", "anshu@gmail.com", "USER", "MALE");
		User himanshu = new User("himanshu", "himanshu@gmail.com", "USER", "MALE");
		List<User> users = new ArrayList<>();
		users.add(admin);
		users.add(anshu);
		users.add(himanshu);
		model.addAttribute("users", users);
		return "users";
	}
	@GetMapping("/if-unless")
	public String ifUnless(Model model) {
		User admin = new User("Admin", "admin@gmail.com", "ADMIN", "MALE");
		User anshu = new User("anshu", "anshu@gmail.com", "USER", "MALE");
		User himanshu = new User("himanshu", "himanshu@gmail.com", "USER", "MALE");
		List<User> users = new ArrayList<>();
		users.add(admin);
		users.add(anshu);
		users.add(himanshu);
		model.addAttribute("users", users);
		return "if-unless";
	}	
	@GetMapping("switch-case")
	public String switchCase(Model model) {
		User user=new User("ANSHU","anshu@gmail.com","USER","MALE");
		model.addAttribute("user", user);
		return "switch-case";
	}
}
