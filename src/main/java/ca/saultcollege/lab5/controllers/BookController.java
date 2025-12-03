package ca.saultcollege.lab5.controllers;

import ca.saultcollege.lab5.repositories.BookEntityRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookEntityRepository bookRepo;

    public BookController(BookEntityRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    @GetMapping
    public String getAllBooks(Model model) {
        model.addAttribute("books", bookRepo.findAll());
        return "bookList";
    }

    @GetMapping("/search")
    public String searchByAuthor(@RequestParam String author, Model model) {
        model.addAttribute("books", bookRepo.findByAuthor(author));
        return "bookList";
    }

//    @GetMapping("/add")
//    public String addBookForm(Model model) {
//        model.addAttribute("book", new BookEntityRepository());
//        return "bookForm";
//    }
}
