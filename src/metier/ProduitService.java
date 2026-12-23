package metier;

import dao.ProduitDao;
import modele.Produit;
import java.sql.SQLException;
import java.util.List;

public class ProduitService {
    private ProduitDao produitDao = new ProduitDao();

    public void ajouter(Produit p) throws SQLException { produitDao.ajouter(p); }
    public void modifier(Produit p) throws SQLException { produitDao.modifier(p); }
    public void supprimer(int id) throws SQLException { produitDao.supprimer(id); }
    public List<Produit> lister() throws SQLException { return produitDao.lister(); }
    public List<Produit> listerSousSeuil() throws SQLException { return produitDao.listerSousSeuil(); }
}
