package com.example.onlinevoting1;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Controller;
	import org.springframework.ui.Model;
	import org.springframework.web.bind.annotation.*;

	import java.util.List;

	@Controller
	public class PageController {

	    @Autowired
	    private ElectionRepository electionRepository;

	    @GetMapping("/homie-page")
	    public String homie(@RequestParam(required = false) String section,
	                        Model model) {

	        model.addAttribute("section", section);

	        if ("admin".equals(section)) {
	            List<Election> list = electionRepository.findAll();
	            model.addAttribute("list", list);
	        }

	        return "homie";
	    }

	    @GetMapping("/home")
	    public String home(@RequestParam(required = false) String section,
	                       Model model) {

	        model.addAttribute("section", section);

	        if ("admin".equals(section)) {
	            model.addAttribute("list", electionRepository.findAll());
	        }

	        return "home";
	    }
	}

