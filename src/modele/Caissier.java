package modele;

public class Caissier {
    private int idCaissier;
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String motDePasse;

    public Caissier() {}

    public Caissier(int idCaissier, String nom, String prenom, String telephone) {
        this(idCaissier, nom, prenom, telephone, null, null);
    }

    public Caissier(int idCaissier, String nom, String prenom, String telephone,
                    String email, String motDePasse) {
        this.idCaissier = idCaissier;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    public int getIdCaissier() { return idCaissier; }
    public void setIdCaissier(int idCaissier) { this.idCaissier = idCaissier; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    @Override
    public String toString() { return nom + " " + prenom; }
}
