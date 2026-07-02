package ca.sheridancollege.jariwadh.controllers;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.jariwadh.beans.Event;

@Controller
public class HomeController {
	
	public static ArrayList<Event> tickets = new ArrayList<Event>();

	@GetMapping("/")
	public String root(Model model) {
		return "RootPage.html";
	}
	
	@GetMapping("/add")
	public String add(Model model) {
		model.addAttribute("ticket", new Event());
		return "AddTicket.html";
	}
	
	@PostMapping("/addTicket")
	public String processaddticket(Model model, @ModelAttribute Event ticket) {
		tickets.add(ticket);
		return "redirect:/add";
	}
	
	@GetMapping("/view")
	public String view(Model model) {
		model.addAttribute("aditya", tickets);
		return "ViewTicket.html";
	}
	
}