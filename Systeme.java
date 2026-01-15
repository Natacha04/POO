//poo sépare les responsabilités 
//modéliser les objets de données, objets 

//dossier - fichier 
// Design pattern Composite  -> arborescence 
// Diagramme : cas d'utilisation, séquence, classe


import java.util.*;

abstract class Systeme {
    protected String nom;
    protected String taille;
    protected String modification;
    protected int auteur;

    public Systeme(String nom, String taille, String modification, int auteur) {
        this.nom = nom;
        this.taille = taille;
        this.modification = modification;
        this.auteur = auteur;
    }

    public String getNom() {
        return nom; 
    }

    public abstract void afficher(String indent);
}


class Fichier extends Systeme {
    public Fichier(String nom, String taille, String modification, int auteur) {
        super(nom, taille, modification, auteur);
        
    }

    @Override
    public void afficher(String indent) {

          System.out.println(indent + "|- " + nom);
    }
}

class Dossier extends Systeme {
    private List<Systeme> children = new ArrayList<>();

  public Dossier(String nom, String taille, String modification, int auteur) {
        super(nom, taille, modification, auteur);
    }


  @Override
  public void afficher(String indent) {
    
     System.out.println(indent + "- " + nom);
  }
  
}

