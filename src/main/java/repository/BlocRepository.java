package repository;

import entity.Bloc;
import org.springframework.data.jpa.repository.JpaRepository;
import entity.Foyer;
import org.springframework.stereotype.Repository;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> { }