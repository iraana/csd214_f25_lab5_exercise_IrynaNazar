package ca.saultcollege.lab5.controllers;

import ca.saultcollege.lab5.repositories.DiscMagEntityRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/discmags")
public class DiscMagController {
    private final DiscMagEntityRepository repo;
    public DiscMagController(DiscMagEntityRepository repo){ this.repo = repo; }

    @GetMapping
    public String getAll(Model model){
        model.addAttribute("discmags", repo.findAll());
        return "discMagList";
    }
}