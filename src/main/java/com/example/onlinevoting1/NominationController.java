package com.example.onlinevoting1;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/nomination")
public class NominationController {

    @Autowired
    private NominationService service;

    // SHOW FORM
    @GetMapping
    public String form(Model model) {
        model.addAttribute("nomination", new Nomination());
        return "nomination";
    }

    // SAVE NOMINATION
    @PostMapping("/save")
    public String save(@ModelAttribute Nomination n) {
        service.save(n);
        return "redirect:/nomination/list";
    }

    // LIST ALL
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "nomination-list";
    }
}
