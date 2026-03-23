package com.MadjouCarole.First.PracticeWork.dto;

import java.sql.Date;
//import java.time.LocalDate;
import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;

//import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@Schema(description = "Classe de récupération des infos fournies depuis l'interface Client ou Postman")
public class ArticleDto {

    public String titre;
    public String auteur;
    public String contenu;
    public LocalDate date;
    public String categorie;
}
