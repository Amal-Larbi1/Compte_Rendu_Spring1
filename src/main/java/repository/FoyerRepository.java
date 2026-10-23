package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import entity.Foyer;
import org.springframework.stereotype.Repository;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> { }