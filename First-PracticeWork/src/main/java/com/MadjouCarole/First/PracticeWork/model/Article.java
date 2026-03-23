package com.MadjouCarole.First.PracticeWork.model;

import java.sql.Date;
import java.time.LocalDate;

import jakarta.persistence.Column;
//import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
public class Article {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false)
    private String contenu;

    @Column(nullable = false)
    private String auteur;

    @Column(nullable = true)
    private LocalDate date;

    @Column(nullable = false)
    private String categorie;

}
