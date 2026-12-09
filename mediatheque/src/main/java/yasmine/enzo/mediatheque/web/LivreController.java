package yasmine.enzo.mediatheque.web;

import yasmine.enzo.mediatheque.modele.Livre;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/livres")

public class LivreController {
    // Une liste écrite en dur, en attendant la base de données (M5)
    private final List<Livre> livres = List.of(
            new Livre("Les Misérables", "Victor Hugo", 1862),
            new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", 1943),
            new Livre("L'Étranger", "Albert Camus", 1942)
    );
    @GetMapping
    public List<Livre> lister() {
        return livres;
    }

    @GetMapping("/compte")
    public int compter() {
        return livres.size();
    }
}


