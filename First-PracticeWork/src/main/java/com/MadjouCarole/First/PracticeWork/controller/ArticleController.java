package com.MadjouCarole.First.PracticeWork.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.MadjouCarole.First.PracticeWork.dto.ArticleDto;
import com.MadjouCarole.First.PracticeWork.model.Article;
import com.MadjouCarole.First.PracticeWork.repository.ArticleRepository;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/articles/")
public class ArticleController {

    private final ArticleRepository articleRepository;

    @Operation(summary = "Endpoint pour La récupération de tous les articles en base de données qu importe le nombre", description = "On a pas besoinde fournir les paramètres pour cet endpoint.")
    @GetMapping
    public ResponseEntity<List<Article>> GetAllArticle() {
        List<Article> articles = articleRepository.findAll();
        System.out.println("articles");

        return ResponseEntity.ok(articles);
    }

    @Operation(summary = "Endpoint pour Créer un article", description = "Pour Créer un article, on utilise une classe Articledto pour avec titre, auteur, date et catégorie renseignée par le Client.")
    @PostMapping
    public ResponseEntity<?> CreerArticle(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "ceci est l'article dto capturé depuis l'interface client") @RequestBody ArticleDto article) {
        Article newArticle = new Article();
        newArticle.setTitre(article.getTitre());
        newArticle.setAuteur(article.getAuteur());
        newArticle.setContenu(article.getContenu());
        newArticle.setDate(article.getDate());
        newArticle.setCategorie(article.getCategorie());

        articleRepository.save(newArticle);
        return ResponseEntity.ok("Article crée avec succès");
    }

    // En attente des 4 autres endpoints obligatoires.

    // Get - /{id}/ *Récupération d'un seul article
    @Operation(summary = "Endpoint pour La récupération d'un seul articles", description = "On a  besoin de fournir l'id de l'article à chercher")
    @GetMapping("/{id}")
    public ResponseEntity<Article> GetPersonbyId(@PathVariable Long id) {
        Optional<Article> article = articleRepository.findById(id);

        if (article.isPresent()) {
            return new ResponseEntity<>(article.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // PUT - /{id}/ *Mise à jour d'un seul article
    @Operation(summary = "Mettre à jour une information sur un article", description = "On a besoin de fournir comme parametre l'identifiant de l'article.")
    @PutMapping("/{id}")
    public ResponseEntity<Article> updatePerson(@PathVariable Long id, @RequestBody Article ArticleDetails) {

        Optional<Article> article = articleRepository.findById(id);

        if (article.isPresent()) {
            Article newArticle = article.get();
            newArticle.setContenu(ArticleDetails.getContenu());
            // newPerson.setname(PersonDetails.getName());

            // newArticle.setPhoneNumber(PersonDetails.getPhoneNumber());

            Article articleUpdated = articleRepository.save(newArticle);

            return new ResponseEntity<>(articleUpdated, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // delete
    @Operation(summary = "Supprimer un article de la base de données", description = "On a besoin de fournir comme parametre l'identifiant de l'article.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> DeleteArticle(@PathVariable Long id) {
        Optional<Article> article = articleRepository.findById(id);

        if (article.isPresent()) {

            articleRepository.delete(article.get());

            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Operation(summary = "Endpoint pour La liste des articles correspondant à un critere de recherche", description = "On a  besoin de fournir le critere de recherche (query)")
    @GetMapping("/search")
    public ResponseEntity<List<Article>> GetPersonsbyQuery(@RequestParam("query") String query) {
        List<Article> articles = articleRepository.GetArticleByQuery(query);
        System.out.println("query : " + query);
        return ResponseEntity.ok(articles);


    }


    @Operation(summary = "Endpoint pour La liste des articles correspondant à une catégorie et une date", description = "On a  besoin de fournir la catégorie et la date")
    @GetMapping("/searchTwo")
    public ResponseEntity<List<Article>> GetPersonsbyCatAndDate(@RequestParam("categorie") String categorie, 
            @RequestParam("date") LocalDate date) {
        List<Article> articles = articleRepository.GetArticleByCategoryOrDate(categorie, date);
        System.out.println("categorie : " + categorie);
        return ResponseEntity.ok(articles);

    }

}