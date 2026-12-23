package dao;

import modele.Caissier;
import modele.LigneVente;
import modele.Produit;
import modele.Vente;
import util.ConnexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VenteDao {

    private CaissierDao caissierDao = new CaissierDao();
    private ProduitDao produitDao = new ProduitDao();

    // Enregistre la vente et ses lignes, et retourne l'id généré
    public int ajouter(Vente v) throws SQLException {
        String sqlVente = "INSERT INTO vente (date_vente, id_caissier) VALUES (?, ?)";
        String sqlLigne = "INSERT INTO ligne_vente (id_vente, id_produit, quantite, prix_unitaire) "
                        + "VALUES (?, ?, ?, ?)";
        try (Connection cn = ConnexionBD.getConnexion()) {
            cn.setAutoCommit(false);
            try {
                int idVente;
                try (PreparedStatement ps = cn.prepareStatement(sqlVente,
                        Statement.RETURN_GENERATED_KEYS)) {
                    ps.setTimestamp(1, new Timestamp(v.getDateVente().getTime()));
                    ps.setInt(2, v.getCaissier().getIdCaissier());
                    ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        rs.next();
                        idVente = rs.getInt(1);
                    }
                }
                try (PreparedStatement ps = cn.prepareStatement(sqlLigne)) {
                    for (LigneVente l : v.getLignes()) {
                        ps.setInt(1, idVente);
                        ps.setInt(2, l.getProduit().getIdProduit());
                        ps.setInt(3, l.getQuantite());
                        ps.setDouble(4, l.getPrixUnitaire());
                        ps.executeUpdate();
                    }
                }
                cn.commit();
                return idVente;
            } catch (SQLException ex) {
                cn.rollback();
                throw ex;
            }
        }
    }

    public Vente trouverParId(int id) throws SQLException {
        String sql = "SELECT * FROM vente WHERE id_vente = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Caissier c = caissierDao.trouverParId(rs.getInt("id_caissier"));
                    Vente v = new Vente(rs.getInt("id_vente"), rs.getTimestamp("date_vente"), c);
                    v.setLignes(listerLignes(id));
                    return v;
                }
            }
        }
        return null;
    }

    public List<Vente> listerParJour(java.util.Date jour) throws SQLException {
        List<Vente> liste = new ArrayList<>();
        String sql = "SELECT * FROM vente WHERE DATE(date_vente) = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(jour.getTime()));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Caissier c = caissierDao.trouverParId(rs.getInt("id_caissier"));
                    Vente v = new Vente(rs.getInt("id_vente"), rs.getTimestamp("date_vente"), c);
                    v.setLignes(listerLignes(v.getIdVente()));
                    liste.add(v);
                }
            }
        }
        return liste;
    }

    private List<LigneVente> listerLignes(int idVente) throws SQLException {
        List<LigneVente> lignes = new ArrayList<>();
        String sql = "SELECT * FROM ligne_vente WHERE id_vente = ?";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idVente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Produit p = produitDao.trouverParId(rs.getInt("id_produit"));
                    lignes.add(new LigneVente(rs.getInt("id_ligne"), p,
                            rs.getInt("quantite"), rs.getDouble("prix_unitaire")));
                }
            }
        }
        return lignes;
    }
}
