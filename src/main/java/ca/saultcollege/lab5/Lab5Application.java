package ca.saultcollege.lab5;

import ca.saultcollege.lab5.entities.*;
import ca.saultcollege.lab5.repositories.*;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class Lab5Application implements CommandLineRunner  {

    private final BookEntityRepository bookRepo;
    private final MagazineEntityRepository magazineRepo;
    private final DiscMagEntityRepository discMagRepo;
    private final TicketEntityRepository ticketRepo;

    public Lab5Application(BookEntityRepository bookRepo, MagazineEntityRepository magazineRepo, DiscMagEntityRepository discMagRepo, TicketEntityRepository ticketRepo) {
        this.bookRepo = bookRepo;
        this.magazineRepo = magazineRepo;
        this.discMagRepo = discMagRepo;
        this.ticketRepo = ticketRepo;
    }


    public static void main(String[] args) {
        SpringApplication.run(Lab5Application.class, args);
    }


    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();

        // --- Books ---
        for (int i = 0; i < 5; i++) {
            BookEntity book = new BookEntity(
                    faker.book().author(),
                    faker.book().title(),
                    Double.parseDouble(faker.commerce().price(10, 100)),
                    faker.number().numberBetween(1, 20)
            );
            book.setName(book.getTitle());
            bookRepo.save(book);
        }

        // --- Magazines ---
        for (int i = 0; i < 5; i++) {
            MagazineEntity mag = new MagazineEntity(
                    faker.number().numberBetween(1, 50),
                    LocalDate.now().plusDays(faker.number().numberBetween(0, 30)),
                    faker.book().title(),
                    Double.parseDouble(faker.commerce().price(5, 50)),
                    faker.number().numberBetween(1, 20)
            );
            mag.setName(mag.getTitle());
            magazineRepo.save(mag);
        }

        // --- DiscMags ---
        for (int i = 0; i < 5; i++) {
            DiscMagEntity disc = new DiscMagEntity(
                    faker.bool().bool(),
                    faker.number().numberBetween(1, 50),
                    LocalDate.now().plusDays(faker.number().numberBetween(0, 30)),
                    faker.book().title(),
                    Double.parseDouble(faker.commerce().price(5, 50)),
                    faker.number().numberBetween(1, 20)
            );
            disc.setName(disc.getTitle());
            discMagRepo.save(disc);
        }

        // --- Tickets ---
        for (int i = 0; i < 5; i++) {
            TicketEntity ticket = new TicketEntity(
                    faker.book().title(),
                    faker.lorem().sentence(),
                    Double.parseDouble(faker.commerce().price(10, 100))
            );
            ticketRepo.save(ticket);
        }

        System.out.println("Database seeded successfully!");
    }
}
