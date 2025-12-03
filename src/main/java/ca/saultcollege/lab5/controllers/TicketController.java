package ca.saultcollege.lab5.controllers;

import ca.saultcollege.lab5.repositories.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/tickets")
public class TicketController {
    private final TicketEntityRepository repo;
    public TicketController(TicketEntityRepository repo){ this.repo = repo; }

    @GetMapping
    public String getAll(Model model){
        model.addAttribute("tickets", repo.findAll());
        return "ticketList";
    }
}
