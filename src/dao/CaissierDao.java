package dao;

import modele.Caissier;
import util.ConnexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CaissierDao {

    public void ajouter(Caissier c) throws SQLException {
        String sql = "INSERT INTO caissier (nom, prenom, telephone, email, mot_de_passe) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getTelephone());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getMotDePasse());
            ps.executeUpdate();
        }
    }

    // Le mot de passe n'est changé que s'il n'est pas vide
    public void modifier(Caissier c) throws SQLException {
        String sql = "UPDATE caissier SET nom = ?, prenom = ?, telephone = ?, email = ?, "
                   + "mot_de_passe = COALESCE(NULLIF(?, ''), mot_de_passe) WHERE id_caissier = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getTelephone());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getMotDePasse() == null ? "" : c.getMotDePasse());
            ps.setInt(6, c.getIdCaissier());
            ps.executeUpdate();
        }
    }

    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM caissier WHERE id_caissier = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Caissier trouverParId(int id) throws SQLException {
        String sql = "SELECT * FROM caissier WHERE id_caissier = ?";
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

    public Caissier authentifier(String identifiant, String nom, String motDePasse)
            throws SQLException {
        String sql = "SELECT * FROM caissier WHERE (email = ? OR telephone = ?) "
                   + "AND nom = ? AND mot_de_passe = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, identifiant);
            ps.setString(2, identifiant);
            ps.setString(3, nom);
            ps.setString(4, motDePasse);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return lireLigne(rs);
                }
            }
        }
        return null;
    }

    public List<Caissier> lister() throws SQLException {
        List<Caissier> liste = new ArrayList<>();
        String sql = "SELECT * FROM caissier";
        try (Connection cn = ConnexionBD.getConnexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(lireLigne(rs));
            }
        }
        return liste;
    }

    private Caissier lireLigne(ResultSet rs) throws SQLException {
        return new Caissier(rs.getInt("id_caissier"), rs.getString("nom"),
                rs.getString("prenom"), rs.getString("telephone"),
                rs.getString("email"), rs.getString("mot_de_passe"));
    }
}
