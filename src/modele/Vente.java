package modele;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Vente {
    private int idVente;
    private Date dateVente;
    private Caissier caissier;
    private List<LigneVente> lignes = new ArrayList<>();

    public Vente() {}

    public Vente(int idVente, Date dateVente, Caissier caissier) {
        this.idVente = idVente;
        this.dateVente = dateVente;
        this.caissier = caissier;
    }

    public double calculerTotal() {
        double total = 0;
        for (LigneVente l : lignes) {
            total += l.sousTotal();
        }
        return total;
    }

    public int getIdVente() { return idVente; }
    public void setIdVente(int idVente) { this.idVente = idVente; }
    public Date getDateVente() { return dateVente; }
    public void setDateVente(Date dateVente) { this.dateVente = dateVente; }
    public Caissier getCaissier() { return caissier; }
    public void setCaissier(Caissier caissier) { this.caissier = caissier; }
    public List<LigneVente> getLignes() { return lignes; }
    public void setLignes(List<LigneVente> lignes) { this.lignes = lignes; }
}
