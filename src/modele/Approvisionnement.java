package modele;

import java.util.Date;

public class Approvisionnement {
    private int idAppro;
    private Date dateAppro;
    private int quantite;
    private Produit produit;

    public Approvisionnement() {}

    public Approvisionnement(int idAppro, Date dateAppro, int quantite, Produit produit) {
        this.idAppro = idAppro;
        this.dateAppro = dateAppro;
        this.quantite = quantite;
        this.produit = produit;
    }

    public int getIdAppro() { return idAppro; }
    public void setIdAppro(int idAppro) { this.idAppro = idAppro; }
    public Date getDateAppro() { return dateAppro; }
    public void setDateAppro(Date dateAppro) { this.dateAppro = dateAppro; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }
}
