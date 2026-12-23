package modele;

public class LigneVente {
    private int idLigne;
    private Produit produit;
    private int quantite;
    private double prixUnitaire;

    public LigneVente() {}

    public LigneVente(int idLigne, Produit produit, int quantite, double prixUnitaire) {
        this.idLigne = idLigne;
        this.produit = produit;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    public double sousTotal() {
        return quantite * prixUnitaire;
    }

    public int getIdLigne() { return idLigne; }
    public void setIdLigne(int idLigne) { this.idLigne = idLigne; }
    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
}
