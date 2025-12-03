package ca.saultcollege.lab5.repositories;

import ca.saultcollege.lab5.entities.DiscMagEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiscMagEntityRepository extends JpaRepository<DiscMagEntity, Long> {
}