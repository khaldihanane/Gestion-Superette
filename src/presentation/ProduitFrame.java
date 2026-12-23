package presentation;

import metier.CategorieService;
import metier.FournisseurService;
import metier.ProduitService;
import modele.Categorie;
import modele.Fournisseur;
import modele.Produit;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class ProduitFrame extends JFrame {
    private ProduitService service = new ProduitService();
    private CategorieService categorieService = new CategorieService();
    private FournisseurService fournisseurService = new FournisseurService();

    private DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Nom", "Code-barres", "Prix", "Stock", "Seuil",
                         "Catégorie", "Fournisseur"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private JTable table = new JTable(model);

    private JTextField txtNom = new JTextField(15);
    private JTextField txtCodeBarres = new JTextField(15);
    private JTextField txtPrix = new JTextField(15);
    private JTextField txtStock = new JTextField(15);
    private JTextField txtSeuil = new JTextField(15);
    private JComboBox<Categorie> cmbCategorie = new JComboBox<>();
    private JComboBox<Fournisseur> cmbFournisseur = new JComboBox<>();

    public ProduitFrame() {
        setTitle("Gestion des produits");
        setSize(800, 550);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel champs = new JPanel(new GridLayout(7, 2, 5, 5));
        champs.add(new JLabel("Nom :"));
        champs.add(txtNom);
        champs.add(new JLabel("Code-barres :"));
        champs.add(txtCodeBarres);
        champs.add(new JLabel("Prix de vente :"));
        champs.add(txtPrix);
        champs.add(new JLabel("Quantité en stock :"));
        champs.add(txtStock);
        champs.add(new JLabel("Seuil d'alerte :"));
        champs.add(txtSeuil);
        champs.add(new JLabel("Catégorie :"));
        champs.add(cmbCategorie);
        champs.add(new JLabel("Fournisseur :"));
        champs.add(cmbFournisseur);

        JPanel boutons = new JPanel();
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");
        boutons.add(btnAjouter);
        boutons.add(btnModifier);
        boutons.add(btnSupprimer);

        JPanel haut = new JPanel(new BorderLayout());
        haut.add(champs, BorderLayout.CENTER);
        haut.add(boutons, BorderLayout.SOUTH);

        add(haut, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAjouter.addActionListener(e -> ajouter());
        btnModifier.addActionListener(e -> modifier());
        btnSupprimer.addActionListener(e -> supprimer());
        table.getSelectionModel().addListSelectionListener(e -> remplirFormulaire());

        chargerCombos();
        charger();
    }

    private void chargerCombos() {
        try {
            for (Categorie c : categorieService.lister()) cmbCategorie.addItem(c);
            for (Fournisseur f : fournisseurService.lister()) cmbFournisseur.addItem(f);
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void charger() {
        model.setRowCount(0);
        try {
            for (Produit p : service.lister()) {
                model.addRow(new Object[]{p.getIdProduit(), p.getNom(), p.getCodeBarres(),
                        p.getPrixVente(), p.getQuantiteStock(), p.getSeuilAlerte(),
                        p.getCategorie(), p.getFournisseur()});
            }
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void remplirFormulaire() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        txtNom.setText(model.getValueAt(row, 1).toString());
        Object cb = model.getValueAt(row, 2);
        txtCodeBarres.setText(cb == null ? "" : cb.toString());
        txtPrix.setText(model.getValueAt(row, 3).toString());
        txtStock.setText(model.getValueAt(row, 4).toString());
        txtSeuil.setText(model.getValueAt(row, 5).toString());
        cmbCategorie.setSelectedItem(model.getValueAt(row, 6));
        cmbFournisseur.setSelectedItem(model.getValueAt(row, 7));
    }

    private void vider() {
        txtNom.setText("");
        txtCodeBarres.setText("");
        txtPrix.setText("");
        txtStock.setText("");
        txtSeuil.setText("");
    }

    // Lit le formulaire ; retourne null si invalide (le message est déjà affiché)
    private Produit lireFormulaire(int id) {
        if (txtNom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le nom est obligatoire.");
            return null;
        }
        Categorie cat = (Categorie) cmbCategorie.getSelectedItem();
        Fournisseur four = (Fournisseur) cmbFournisseur.getSelectedItem();
        if (cat == null || four == null) {
            JOptionPane.showMessageDialog(this,
                    "Créez d'abord au moins une catégorie et un fournisseur.");
            return null;
        }
        try {
            double prix = Double.parseDouble(txtPrix.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            int seuil = Integer.parseInt(txtSeuil.getText().trim());
            String code = txtCodeBarres.getText().trim();
            return new Produit(id, txtNom.getText().trim(), code.isEmpty() ? null : code,
                    prix, stock, seuil, cat, four);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Prix, stock et seuil doivent être des nombres valides.");
            return null;
        }
    }

    private void ajouter() {
        Produit p = lireFormulaire(0);
        if (p == null) return;
        try {
            service.ajouter(p);
            vider();
            charger();
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void modifier() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un produit dans le tableau.");
            return;
        }
        Produit p = lireFormulaire((int) model.getValueAt(row, 0));
        if (p == null) return;
        try {
            service.modifier(p);
            charger();
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void supprimer() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un produit dans le tableau.");
            return;
        }
        try {
            service.supprimer((int) model.getValueAt(row, 0));
            vider();
            charger();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Suppression impossible (produit déjà vendu ou approvisionné ?) : " + ex.getMessage());
        }
    }

    private void erreur(SQLException ex) {
        JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
    }
}
