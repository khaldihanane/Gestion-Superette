package metier;

import dao.CaissierDao;
import modele.Caissier;
import java.sql.SQLException;
import java.util.List;

public class CaissierService {
    private CaissierDao caissierDao = new CaissierDao();

    public void ajouter(Caissier c) throws SQLException { caissierDao.ajouter(c); }
    public void modifier(Caissier c) throws SQLException { caissierDao.modifier(c); }
    public void supprimer(int id) throws SQLException { caissierDao.supprimer(id); }
    public List<Caissier> lister() throws SQLException { return caissierDao.lister(); }

    public Caissier authentifier(String identifiant, String nom, String motDePasse)
            throws SQLException {
        return caissierDao.authentifier(identifiant, nom, motDePasse);
    }
}
