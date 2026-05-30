package model;

public class Article {
    private int idArticle;
    private String nom;
    private String type;
    private double prixUnitaire;
    private int quantiteStock;
    private Fournisseur fournisseur;


    public Article(int idArticle, String nom, String type, double prixUnitaire, int quantiteStock, Fournisseur fournisseur) {
        this.idArticle = idArticle;
        this.nom = nom;
        this.type = type;
        this.prixUnitaire = prixUnitaire;
        this.quantiteStock = quantiteStock;
        this.fournisseur = fournisseur;
    }

    public Article(String nom, String type, double prixUnitaire, int quantiteStock, Fournisseur fournisseur) {
        this.nom = nom;
        this.type = type;
        this.prixUnitaire = prixUnitaire;
        this.quantiteStock = quantiteStock;
        this.fournisseur = fournisseur;
    }

    
    public int getIdArticle() { 
        return idArticle; 
    }
    
    public void setIdArticle(int idArticle) { 
        this.idArticle = idArticle; 
    }

    public String getNom() { 
        return nom; 
    }
    
    public void setNom(String nom) { 
        this.nom = nom; 
    }

    public String getType() { 
        return type; 
    }
    
    public void setType(String type) { 
        this.type = type; 
    }

    public double getPrixUnitaire() { 
        return prixUnitaire; 
    }
    
    public void setPrixUnitaire(double prixUnitaire) { 
        this.prixUnitaire = prixUnitaire; 
    }

    public int getQuantiteStock() { 
        return quantiteStock; 
    }
    
    public void setQuantiteStock(int quantiteStock) { 
        this.quantiteStock = quantiteStock; 
    }

    public Fournisseur getFournisseur() { 
        return fournisseur; 
    }
    
    public void setFournisseur(Fournisseur fournisseur) { 
        this.fournisseur = fournisseur; 
    }
}