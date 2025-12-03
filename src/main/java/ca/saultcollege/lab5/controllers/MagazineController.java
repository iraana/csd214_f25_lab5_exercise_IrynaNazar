package ca.saultcollege.lab5.controllers;

import ca.saultcollege.lab5.repositories.MagazineEntityRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/magazines")
public class MagazineController {
    private final MagazineEntityRepository repo;
    public MagazineController(MagazineEntityRepository repo) { this.repo = repo; }

    @GetMapping
    public String getAll(Model model){
        model.addAttribute("magazines", repo.findAll());
        return "magazineList";
    }
}
