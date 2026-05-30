package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Fournisseur;

public class FournisseurDAO {


    public List<Fournisseur> recupererTousLesFournisseurs() {
        List<Fournisseur> liste = new ArrayList<>();
        String sql = "SELECT * FROM FOURNISSEUR ORDER BY nom ASC";

        try (Connection con = ConnexionBD.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Fournisseur f = new Fournisseur(
                    rs.getInt("id_fournisseur"),
                    rs.getString("nom"),
                    rs.getString("telephone"),
                    rs.getString("email"),
                    rs.getString("adresse")
                );
                liste.add(f);
            }
        } catch (SQLException e) {
            System.out.println("[ERREUR] Impossible de lister les fournisseurs dans FournisseurDAO.");
            e.printStackTrace();
        }
        return liste;
    }
// ajouter un Fourn
    public boolean ajouterFournisseur(Fournisseur f) {
        String sql = "INSERT INTO FOURNISSEUR (nom, telephone, email, adresse) VALUES (?, ?, ?, ?)";
        
        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, f.getNom());
            pst.setString(2, f.getTelephone());
            pst.setString(3, f.getEmail());
            pst.setString(4, f.getAdresse());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("[ERREUR] Échec de l'insertion du fournisseur.");
            e.printStackTrace();
            return false;
        }
    }

// modifier un Fourn
    public boolean modifierFournisseur(Fournisseur f) {
        String sql = "UPDATE FOURNISSEUR SET nom = ?, telephone = ?, email = ?, adresse = ? WHERE id_fournisseur = ?";
        
        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setString(1, f.getNom());
            pst.setString(2, f.getTelephone());
            pst.setString(3, f.getEmail());
            pst.setString(4, f.getAdresse());
            pst.setInt(5, f.getIdFournisseur());
            
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("[ERREUR] Échec de la modification du fournisseur.");
            e.printStackTrace();
            return false;
        }
    }

// supprimer un Fourn
    public boolean supprimerFournisseur(int idFournisseur) {
        String sql = "DELETE FROM FOURNISSEUR WHERE id_fournisseur = ?";
        
        try (Connection con = ConnexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            pst.setInt(1, idFournisseur);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("[ERREUR] Échec de la suppression du fournisseur.");
            e.printStackTrace();
            return false;
        }
    }
}