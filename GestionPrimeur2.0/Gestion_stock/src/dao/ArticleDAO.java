package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Article;     
import model.Fournisseur; 

public class ArticleDAO {

    public List<Article> recupererTousLesArticles() {
        List<Article> liste = new ArrayList<>();
        String sql = "SELECT a.*, f.nom AS nom_fourn, f.telephone, f.email, f.adresse " +
                     "FROM ARTICLE a " +
                     "INNER JOIN FOURNISSEUR f ON a.id_fournisseur = f.id_fournisseur";

        try (Connection con = ConnexionBD.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Fournisseur f = new Fournisseur(
                    rs.getInt("id_fournisseur"),
                    rs.getString("nom_fourn"),
                    rs.getString("telephone"),
                    rs.getString("email"),
                    rs.getString("adresse")
                );

                Article art = new Article(
                    rs.getInt("id_article"),
                    rs.getString("nom"),
                    rs.getString("type"),
                    rs.getDouble("prix_unitaire"),
                    rs.getInt("quantite_stock"),
                    f
                );
                liste.add(art);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    // ajouter
    public boolean ajouterArticle(Article art) {
        String sql = "INSERT INTO ARTICLE (nom, type, prix_unitaire, quantite_stock, id_fournisseur) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, art.getNom());
            pst.setString(2, art.getType());
            pst.setDouble(3, art.getPrixUnitaire());
            pst.setInt(4, art.getQuantiteStock());
            pst.setInt(5, art.getFournisseur().getIdFournisseur());
            
            return pst.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.out.println("[ERREUR] Échec de l'insertion de l'article.");
            e.printStackTrace();
            return false;
        }
    }

    // modifier
    public boolean modifierArticle(Article art) {
        String sql = "UPDATE ARTICLE SET nom = ?, type = ?, prix_unitaire = ?, quantite_stock = ? WHERE id_article = ?";
        
        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, art.getNom());
            pst.setString(2, art.getType());
            pst.setDouble(3, art.getPrixUnitaire());
            pst.setInt(4, art.getQuantiteStock());
            pst.setInt(5, art.getIdArticle());
            
            return pst.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // supprimer
    public boolean supprimerArticle(int idArticle) {
        String sql = "DELETE FROM ARTICLE WHERE id_article = ?";
        
        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setInt(1, idArticle);
            return pst.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}