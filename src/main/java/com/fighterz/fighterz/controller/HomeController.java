package com.fighterz.fighterz.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.fighterz.fighterz.model.Fighter;
import org.springframework.ui.Model;
import com.fighterz.fighterz.service.FighterService;

@Controller
public class HomeController {

	private final FighterService fighterservice;
	
	public HomeController(FighterService fighterservice) {
		this.fighterservice = fighterservice;
	}
	
	
    @GetMapping("/")
    public String home() {
        return "index";
    }
    
   @GetMapping("/fighters-page")
   public String fightersPage(Model model){
	   List<Fighter> fighters = fighterservice.getAllFighters();
	   
	   model.addAttribute("fighers", fighters);
	   
	   return "fighters";
   }
    
}
