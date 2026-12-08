# Médiathèque : projet de départ

Projet de départ du module POO & Java (UniLaSalle Amiens, I3ARIOC 2026-2027).
Spring Boot 4, Java 25, Maven. C'est le projet que génère start.spring.io en
M4 (Spring Web, Spring Data JPA, H2 Database, Validation), avec en plus les
packages `modele` et `web`, encore vides.

## Récupérer le projet

Le bouton **Use this template** en haut de cette page crée une copie dans votre
compte GitHub. Clonez ensuite votre copie :

```bash
git clone https://github.com/votre-compte/mediatheque.git
```

Sans compte GitHub : **Code > Download ZIP**, puis décompressez l'archive.

## Ouvrir dans IntelliJ IDEA

1. **File > Open**, puis choisissez le dossier du projet : le dossier, pas le zip.
2. IntelliJ reconnaît un projet Maven et télécharge les bibliothèques.
   Attendez que la barre de progression en bas de la fenêtre disparaisse.
3. Vérifiez Java 25 : **File > Project Structure > Project**, champ **SDK**.
4. Ouvrez `src/main/java/fr/unilasalle/mediatheque/MediathequeApplication.java`
   et cliquez sur le triangle vert à gauche de `public class`.

La console affiche `Started MediathequeApplication`, et http://localhost:8080
une « Whitelabel Error Page » (404). C'est normal : aucune adresse n'est encore
définie.

Sans IntelliJ, depuis le dossier du projet :

```bash
./mvnw spring-boot:run        # Windows : mvnw.cmd spring-boot:run
```

## Contenu

```
pom.xml                         le projet pour Maven : Java 25, dépendances
src/main/java/fr/unilasalle/mediatheque/
    MediathequeApplication.java le point de départ, à ne pas modifier
    modele/                     vos classes métier (Livre, en M4)
    web/                        vos contrôleurs (LivreController, en M4)
src/main/resources/
    application.properties      les réglages
```

Toutes vos classes vont dans `fr.unilasalle.mediatheque` ou un de ses
sous-packages. En dehors, Spring ne les voit pas.
