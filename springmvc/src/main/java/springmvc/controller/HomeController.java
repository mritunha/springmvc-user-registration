package springmvc.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/first")
public class HomeController {
	
@RequestMapping(path="/home",method = RequestMethod.GET)
	public String home(Model model) {
	// here we are adding the attribute to get value in the view
	model.addAttribute("name","Mrityunjay Yadav");
	List<String> friends=new ArrayList<String>();
	
	friends.add("Rachit");
	friends.add("Ravi Mukherejee");
	model.addAttribute("fri",friends);
	
	System.out.println("hello view");
		return "index";
		
	}
@RequestMapping("/about")
public String about(Model md) {
	
	md.addAttribute("id",1234);
	
	System.out.println("This is about page");
	return "about";
}
	
@RequestMapping("/help")
public String help(ModelAndView mav) {

	
	mav.addObject("name","uttam");
	mav.addObject("id",23);
	

	
	
	return "help";
}


}
