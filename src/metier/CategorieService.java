package metier;

import dao.CategorieDao;
import modele.Categorie;
import java.sql.SQLException;
import java.util.List;

public class CategorieService {
    private CategorieDao categorieDao = new CategorieDao();

    public void ajouter(Categorie c) throws SQLException { categorieDao.ajouter(c); }
    public void modifier(Categorie c) throws SQLException { categorieDao.modifier(c); }
    public void supprimer(int id) throws SQLException { categorieDao.supprimer(id); }
    public List<Categorie> lister() throws SQLException { return categorieDao.lister(); }
}
