package dao;

import modele.Fournisseur;
import util.ConnexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FournisseurDao {

    public void ajouter(Fournisseur f) throws SQLException {
        String sql = "INSERT INTO fournisseur (nom, telephone, email, adresse) VALUES (?, ?, ?, ?)";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, f.getNom());
            ps.setString(2, f.getTelephone());
            ps.setString(3, f.getEmail());
            ps.setString(4, f.getAdresse());
            ps.executeUpdate();
        }
    }

    public void modifier(Fournisseur f) throws SQLException {
        String sql = "UPDATE fournisseur SET nom = ?, telephone = ?, email = ?, adresse = ? "
                   + "WHERE id_fournisseur = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, f.getNom());
            ps.setString(2, f.getTelephone());
            ps.setString(3, f.getEmail());
            ps.setString(4, f.getAdresse());
            ps.setInt(5, f.getIdFournisseur());
            ps.executeUpdate();
        }
    }

    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM fournisseur WHERE id_fournisseur = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Fournisseur trouverParId(int id) throws SQLException {
        String sql = "SELECT * FROM fournisseur WHERE id_fournisseur = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return lireLigne(rs);
                }
            }
        }
        return null;
    }

    public List<Fournisseur> lister() throws SQLException {
        List<Fournisseur> liste = new ArrayList<>();
        String sql = "SELECT * FROM fournisseur";
        try (Connection cn = ConnexionBD.getConnexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(lireLigne(rs));
            }
        }
        return liste;
    }

    private Fournisseur lireLigne(ResultSet rs) throws SQLException {
        return new Fournisseur(rs.getInt("id_fournisseur"), rs.getString("nom"),
                rs.getString("telephone"), rs.getString("email"), rs.getString("adresse"));
    }
}
