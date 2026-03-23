

### Noms & Prénoms : CHENDJOU MADJOU CAROLE MANUELLA
### Matricule : 24G2721

<div align="center" color="green">

### UTILISATION DU TRAVAIL EFFECTUÉ

#### INSTALLATION : 

</div>
Un fois sur le ce dépôt, clonez le dans un répertoire de travail. 
pour l'utiliser sans problème, assurez vous d'avoir installé : 

* Java (n'importe quelle version)
  ```bash
  sudo apt install #Version de java correspondante
  ```
* Maven :
  ```bash
  sudo apt install maven
  ```


Ensuite entrez dans le dossier $First-PracticeWork$ 
Puis, rendez vous dans le dossier : */First-PracticeWork/src/main/resources*, et là ouvrez le fichier **application.properties** et modifier le **nom de la base de donnée MySQL**, le *nom* d'utilisateur et le mot de passe de votre MySQL


Ensuite tapez : 
```bash
 $ mvn install 
  ```
pour installer les dépendances néccessaires. 

Cela fait, Tapez maintenant :
```bash
 $ mvn spring-boot:run 
  ```
pour démarrer l'application Backend qui démarrera sur : **http://localhost:8080/** par défaut si votre port 8080 n'est pas occupé.

* Assurez vous d'avoir Postman, l'application, et si vous ne l'avez pas.
* Assurez Rendez-vous sur **http://localhost:8080/swagger-ui/index.html** Pour lire la doculentation sur les api et éventuellement les tester. De là vous aurez toutes information néccessaires sur les API



<!--- Pour Les utilisateurs ayant PostMan , importez le fichier .json de ce repo comme collection pour tester directement l'api depuis postman. -->