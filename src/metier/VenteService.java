package metier;

import dao.ProduitDao;
import dao.VenteDao;
import modele.LigneVente;
import modele.Produit;
import modele.Vente;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public class VenteService {
    private VenteDao venteDao = new VenteDao();
    private ProduitDao produitDao = new ProduitDao();

    public int enregistrerVente(Vente v) throws SQLException {
        if (v.getLignes().isEmpty()) {
            throw new IllegalArgumentException("La vente doit contenir au moins un produit.");
        }
        // 1. Vérifier le stock de chaque ligne avant d'enregistrer quoi que ce soit
        for (LigneVente l : v.getLignes()) {
            if (l.getQuantite() <= 0) {
                throw new IllegalArgumentException("La quantité doit être positive.");
            }
            Produit p = produitDao.trouverParId(l.getProduit().getIdProduit());
            if (p.getQuantiteStock() < l.getQuantite()) {
                throw new IllegalArgumentException("Stock insuffisant pour le produit : "
                        + p.getNom() + " (disponible : " + p.getQuantiteStock() + ").");
            }
        }
        // 2. Enregistrer la vente
        v.setDateVente(new Date());
        int idVente = venteDao.ajouter(v);
        // 3. Diminuer le stock
        for (LigneVente l : v.getLignes()) {
            Produit p = produitDao.trouverParId(l.getProduit().getIdProduit());
            produitDao.modifierStock(p.getIdProduit(), p.getQuantiteStock() - l.getQuantite());
        }
        return idVente;
    }

    public Vente trouverParId(int id) throws SQLException {
        return venteDao.trouverParId(id);
    }

    public double totalDuJour(Date jour) throws SQLException {
        double total = 0;
        for (Vente v : venteDao.listerParJour(jour)) {
            total += v.calculerTotal();
        }
        return total;
    }
}
