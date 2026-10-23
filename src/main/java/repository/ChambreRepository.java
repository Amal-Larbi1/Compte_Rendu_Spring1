package repository;

import entity.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import entity.Foyer;
import org.springframework.stereotype.Repository;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> { }