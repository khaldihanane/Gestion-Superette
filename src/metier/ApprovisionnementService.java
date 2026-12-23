package metier;

import dao.ApprovisionnementDao;
import dao.ProduitDao;
import modele.Approvisionnement;
import modele.Produit;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public class ApprovisionnementService {
    private ApprovisionnementDao approDao = new ApprovisionnementDao();
    private ProduitDao produitDao = new ProduitDao();

    public void approvisionner(int idProduit, int quantite) throws SQLException {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité reçue doit être positive.");
        }
        Produit p = produitDao.trouverParId(idProduit);
        if (p == null) {
            throw new IllegalArgumentException("Produit introuvable.");
        }
        produitDao.modifierStock(idProduit, p.getQuantiteStock() + quantite);
        approDao.ajouter(new Approvisionnement(0, new Date(), quantite, p));
    }

    public List<Approvisionnement> lister() throws SQLException {
        return approDao.lister();
    }
}
