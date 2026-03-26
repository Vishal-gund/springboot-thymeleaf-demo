package in.vg.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.vg.main.entities.User;
import in.vg.main.services.UserService;

@Controller
public class MyController{
	@Autowired
	private UserService service;
	
	@GetMapping("/register")
	public String openPage(Model model){
		model.addAttribute("user",new User());
	    return "register";
	}
	
	
	@PostMapping("/regForm/save")
	public String submitRegForm(@ModelAttribute("user")User user,Model model) {
		boolean status = service.registerUser(user);
		if(status) {
			model.addAttribute("user", user);
		}
		
		return "register-success";
	}

}