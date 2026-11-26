package com.example.onlinevoting1;
   import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Controller;
	import org.springframework.ui.Model;
	import org.springframework.web.bind.annotation.*;

	@Controller
	@RequestMapping("/admin")
	public class AdminController {

	    @Autowired
	    private ElectionService electionService;

	    @GetMapping("")
	    public String adminHome(Model model) {
	        model.addAttribute("list", electionService.getAll());
	        return "admin";
	    }

	    @PostMapping("/election")
	    public String createElection(@ModelAttribute Election election) {
	        election.setStatus("ACTIVE");
	        electionService.save(election);
	        return "redirect:/admin";
	    }
	}

