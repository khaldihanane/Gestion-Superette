package modele;

public class Produit {
    private int idProduit;
    private String nom;
    private String codeBarres;
    private double prixVente;
    private int quantiteStock;
    private int seuilAlerte;
    private Categorie categorie;
    private Fournisseur fournisseur;

    public Produit() {}

    public Produit(int idProduit, String nom, String codeBarres, double prixVente,
                   int quantiteStock, int seuilAlerte,
                   Categorie categorie, Fournisseur fournisseur) {
        this.idProduit = idProduit;
        this.nom = nom;
        this.codeBarres = codeBarres;
        this.prixVente = prixVente;
        this.quantiteStock = quantiteStock;
        this.seuilAlerte = seuilAlerte;
        this.categorie = categorie;
        this.fournisseur = fournisseur;
    }

    public boolean estSousSeuil() {
        return quantiteStock < seuilAlerte;
    }

    public int getIdProduit() { return idProduit; }
    public void setIdProduit(int idProduit) { this.idProduit = idProduit; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getCodeBarres() { return codeBarres; }
    public void setCodeBarres(String codeBarres) { this.codeBarres = codeBarres; }
    public double getPrixVente() { return prixVente; }
    public void setPrixVente(double prixVente) { this.prixVente = prixVente; }
    public int getQuantiteStock() { return quantiteStock; }
    public void setQuantiteStock(int quantiteStock) { this.quantiteStock = quantiteStock; }
    public int getSeuilAlerte() { return seuilAlerte; }
    public void setSeuilAlerte(int seuilAlerte) { this.seuilAlerte = seuilAlerte; }
    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }
    public Fournisseur getFournisseur() { return fournisseur; }
    public void setFournisseur(Fournisseur fournisseur) { this.fournisseur = fournisseur; }

    @Override
    public String toString() { return nom; }
}
