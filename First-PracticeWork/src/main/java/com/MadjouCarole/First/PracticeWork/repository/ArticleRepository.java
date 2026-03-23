package com.MadjouCarole.First.PracticeWork.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.MadjouCarole.First.PracticeWork.model.Article;

//import jakarta.persistence.Query;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    @Query(value = """
           Select * From article
            Where titre = :query
            OR contenu LIKE CONCAT('%',:query,'%')
            """, nativeQuery = true)
    List<Article> GetArticleByQuery(@Param("query") String query);


    @Query(value = """
            Select * From article
             Where categorie = :categorie
             AND date = :date
             """, nativeQuery = true)
    List<Article> GetArticleByCategoryOrDate(@Param("categorie") String categorie, @Param("date") LocalDate date);
}
