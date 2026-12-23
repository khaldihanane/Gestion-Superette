package dao;

import modele.Categorie;
import modele.Fournisseur;
import modele.Produit;
import util.ConnexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduitDao {

    private CategorieDao categorieDao = new CategorieDao();
    private FournisseurDao fournisseurDao = new FournisseurDao();

    public void ajouter(Produit p) throws SQLException {
        String sql = "INSERT INTO produit (nom, code_barres, prix_vente, quantite_stock, "
                   + "seuil_alerte, id_categorie, id_fournisseur) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNom());
            ps.setString(2, p.getCodeBarres());
            ps.setDouble(3, p.getPrixVente());
            ps.setInt(4, p.getQuantiteStock());
            ps.setInt(5, p.getSeuilAlerte());
            ps.setInt(6, p.getCategorie().getIdCategorie());
            ps.setInt(7, p.getFournisseur().getIdFournisseur());
            ps.executeUpdate();
        }
    }

    public void modifier(Produit p) throws SQLException {
        String sql = "UPDATE produit SET nom = ?, code_barres = ?, prix_vente = ?, "
                   + "quantite_stock = ?, seuil_alerte = ?, id_categorie = ?, id_fournisseur = ? "
                   + "WHERE id_produit = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNom());
            ps.setString(2, p.getCodeBarres());
            ps.setDouble(3, p.getPrixVente());
            ps.setInt(4, p.getQuantiteStock());
            ps.setInt(5, p.getSeuilAlerte());
            ps.setInt(6, p.getCategorie().getIdCategorie());
            ps.setInt(7, p.getFournisseur().getIdFournisseur());
            ps.setInt(8, p.getIdProduit());
            ps.executeUpdate();
        }
    }

    public void modifierStock(int idProduit, int nouveauStock) throws SQLException {
        String sql = "UPDATE produit SET quantite_stock = ? WHERE id_produit = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, nouveauStock);
            ps.setInt(2, idProduit);
            ps.executeUpdate();
        }
    }

    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM produit WHERE id_produit = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Produit trouverParId(int id) throws SQLException {
        String sql = "SELECT * FROM produit WHERE id_produit = ?";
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

    public List<Produit> lister() throws SQLException {
        List<Produit> liste = new ArrayList<>();
        String sql = "SELECT * FROM produit";
        try (Connection cn = ConnexionBD.getConnexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(lireLigne(rs));
            }
        }
        return liste;
    }

    public List<Produit> listerSousSeuil() throws SQLException {
        List<Produit> liste = new ArrayList<>();
        String sql = "SELECT * FROM produit WHERE quantite_stock < seuil_alerte";
        try (Connection cn = ConnexionBD.getConnexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(lireLigne(rs));
            }
        }
        return liste;
    }

    private Produit lireLigne(ResultSet rs) throws SQLException {
        Categorie cat = categorieDao.trouverParId(rs.getInt("id_categorie"));
        Fournisseur four = fournisseurDao.trouverParId(rs.getInt("id_fournisseur"));
        return new Produit(rs.getInt("id_produit"), rs.getString("nom"),
                rs.getString("code_barres"), rs.getDouble("prix_vente"),
                rs.getInt("quantite_stock"), rs.getInt("seuil_alerte"), cat, four);
    }
}
