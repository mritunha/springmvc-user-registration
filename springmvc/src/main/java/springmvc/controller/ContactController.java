package springmvc.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import springmvc.model.User;
import springmvc.service.UserService;



@Controller
@RequestMapping("/")
public class ContactController {

	@Autowired
	private UserService userService;
	@ModelAttribute
	public void Commondet(Model m) {
		m.addAttribute("Header","Creating  Form ");
		m.addAttribute("Header2","Form Created");
	}
	
	@RequestMapping("/contact")
	public String Showform(Model m) {
		
		return "contact";
	}
	
	@RequestMapping(path = "/processesform",method = RequestMethod.POST)
	//sending data from view to controller
	public String handleform(@ModelAttribute User user, Model md) {
	
//		md.addAttribute("user",user);
	
//	// sending data from controller to view
//	md.addAttribute("name",UserName);
//	md.addAttribute("Email",userEmail);
//	md.addAttribute("pass",UserPassword);
		
		this.userService.createUser(user);
		if(user.getUsername().isBlank()|| user.getPassword().isBlank() || user.getEmail().isBlank()) {
			
			return "redirect:/contact";
		}
		
		
		
		
		
		return "success";
		
	}
}
/*    this is the use of requestparam very lengthy so above i had used is the modelAttributee annotation
@Controller
@RequestMapping("/")
public class ContactController {

	
	@RequestMapping("/contact")
	public String Showform() {
		return "contact";
	}
	
	@RequestMapping(path = "/processesform",method = RequestMethod.POST)
	//sending data from view to controller
	public String handleform(@RequestParam ("email") String userEmail,
			@RequestParam ("username") String UserName,
			@RequestParam ("password") String UserPassword , Model md) {
	User user= new User();
	user.setEmail(userEmail);
	user.setPassword(UserPassword);
	user.setUsername(UserName);
	System.out.println(user);
	
	md.addAttribute("user" , user);
	
//	// sending data from controller to view
//	md.addAttribute("name",UserName);
//	md.addAttribute("Email",userEmail);
//	md.addAttribute("pass",UserPassword);
		
		return "success";
		
	}
}
*/