package ca.saultcollege.lab5.controllers;

import ca.saultcollege.lab5.entities.BookEntity;
import ca.saultcollege.lab5.repositories.BookEntityRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookEntityRepository repo;

    public BookController(BookEntityRepository bookRepo) {
        this.repo = bookRepo;
    }

    @GetMapping
    public String listBooks(@RequestParam(required = false) String author,
                            @RequestParam(required = false) String title,
                            Model model) {

        if (author != null && !author.isBlank()) {
            model.addAttribute("books", repo.findByAuthorContainingIgnoreCase(author));
            model.addAttribute("searchQuery", author);
            model.addAttribute("searchType", "author");
        } else if (title != null && !title.isBlank()) {
            model.addAttribute("books", repo.findByTitleContainingIgnoreCase(title));
            model.addAttribute("searchQuery", title);
            model.addAttribute("searchType", "title");
        } else {
            model.addAttribute("books", repo.findAll());
            model.addAttribute("searchQuery", "");
            model.addAttribute("searchType", "");
        }

        return "bookList";
    }

    @GetMapping("/add")
    public String addBookForm(Model model) {
        model.addAttribute("book", new BookEntity());
        return "bookForm";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") BookEntity book) {
        book.setName(book.getTitle());
        repo.save(book);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        BookEntity book = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Book Id: " + id));
        model.addAttribute("book", book);
        return "bookForm";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/books";
    }
}
