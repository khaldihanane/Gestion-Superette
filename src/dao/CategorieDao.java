package dao;

import modele.Categorie;
import util.ConnexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategorieDao {

    public void ajouter(Categorie c) throws SQLException {
        String sql = "INSERT INTO categorie (libelle) VALUES (?)";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getLibelle());
            ps.executeUpdate();
        }
    }

    public void modifier(Categorie c) throws SQLException {
        String sql = "UPDATE categorie SET libelle = ? WHERE id_categorie = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, c.getLibelle());
            ps.setInt(2, c.getIdCategorie());
            ps.executeUpdate();
        }
    }

    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM categorie WHERE id_categorie = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Categorie trouverParId(int id) throws SQLException {
        String sql = "SELECT * FROM categorie WHERE id_categorie = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Categorie(rs.getInt("id_categorie"), rs.getString("libelle"));
                }
            }
        }
        return null;
    }

    public List<Categorie> lister() throws SQLException {
        List<Categorie> liste = new ArrayList<>();
        String sql = "SELECT * FROM categorie";
        try (Connection cn = ConnexionBD.getConnexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(new Categorie(rs.getInt("id_categorie"), rs.getString("libelle")));
            }
        }
        return liste;
    }
}
