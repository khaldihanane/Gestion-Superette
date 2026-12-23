package metier;

import dao.FournisseurDao;
import modele.Fournisseur;
import java.sql.SQLException;
import java.util.List;

public class FournisseurService {
    private FournisseurDao fournisseurDao = new FournisseurDao();

    public void ajouter(Fournisseur f) throws SQLException { fournisseurDao.ajouter(f); }
    public void modifier(Fournisseur f) throws SQLException { fournisseurDao.modifier(f); }
    public void supprimer(int id) throws SQLException { fournisseurDao.supprimer(id); }
    public List<Fournisseur> lister() throws SQLException { return fournisseurDao.lister(); }
}
