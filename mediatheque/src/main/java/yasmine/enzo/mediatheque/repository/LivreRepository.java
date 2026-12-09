package yasmine.enzo.mediatheque.repository;

import yasmine.enzo.mediatheque.modele.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRepository extends JpaRepository<Livre, Long> {
}