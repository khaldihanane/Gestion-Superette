package dao;

import modele.Approvisionnement;
import modele.Produit;
import util.ConnexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApprovisionnementDao {

    private ProduitDao produitDao = new ProduitDao();

    public void ajouter(Approvisionnement a) throws SQLException {
        String sql = "INSERT INTO approvisionnement (date_appro, quantite, id_produit) VALUES (?, ?, ?)";
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setTimestamp(1, new Timestamp(a.getDateAppro().getTime()));
            ps.setInt(2, a.getQuantite());
            ps.setInt(3, a.getProduit().getIdProduit());
            ps.executeUpdate();
        }
    }

    public List<Approvisionnement> lister() throws SQLException {
        List<Approvisionnement> liste = new ArrayList<>();
        String sql = "SELECT * FROM approvisionnement ORDER BY date_appro DESC";
        try (Connection cn = ConnexionBD.getConnexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Produit p = produitDao.trouverParId(rs.getInt("id_produit"));
                liste.add(new Approvisionnement(rs.getInt("id_appro"),
                        rs.getTimestamp("date_appro"), rs.getInt("quantite"), p));
            }
        }
        return liste;
    }
}
