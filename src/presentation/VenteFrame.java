package presentation;

import metier.ProduitService;
import metier.VenteService;
import modele.Caissier;
import modele.LigneVente;
import modele.Produit;
import modele.Vente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

public class VenteFrame extends JFrame {
    private Caissier caissier;
    private ProduitService produitService = new ProduitService();
    private VenteService venteService = new VenteService();
    private Vente panier = new Vente();

    private JComboBox<Produit> cmbProduit = new JComboBox<>();
    private JTextField txtQuantite = new JTextField(5);
    private DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Produit", "Prix", "Quantité", "Sous-total"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private JTable table = new JTable(model);
    private JLabel lblTotal = new JLabel("Total : 0.0 DA");

    public VenteFrame(Caissier caissier) {
        this.caissier = caissier;
        setTitle("Nouvelle vente - Caissier : " + caissier);
        setSize(650, 450);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel haut = new JPanel();
        haut.add(new JLabel("Produit :"));
        haut.add(cmbProduit);
        haut.add(new JLabel("Quantité :"));
        haut.add(txtQuantite);
        JButton btnAjouter = new JButton("Ajouter au panier");
        haut.add(btnAjouter);

        JPanel bas = new JPanel();
        JButton btnRetirer = new JButton("Retirer la ligne");
        JButton btnValider = new JButton("Valider la vente");
        bas.add(lblTotal);
        bas.add(btnRetirer);
        bas.add(btnValider);

        add(haut, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bas, BorderLayout.SOUTH);

        btnAjouter.addActionListener(e -> ajouterAuPanier());
        btnRetirer.addActionListener(e -> retirer());
        btnValider.addActionListener(e -> valider());

        chargerProduits();
    }

    private void chargerProduits() {
        try {
            for (Produit p : produitService.lister()) cmbProduit.addItem(p);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }

    private void ajouterAuPanier() {
        Produit p = (Produit) cmbProduit.getSelectedItem();
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Aucun produit disponible.");
            return;
        }
        int qte;
        try {
            qte = Integer.parseInt(txtQuantite.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La quantité doit être un nombre entier.");
            return;
        }
        if (qte <= 0) {
            JOptionPane.showMessageDialog(this, "La quantité doit être positive.");
            return;
        }
        // Si le produit est déjà dans le panier, on additionne les quantités
        boolean trouve = false;
        for (LigneVente l : panier.getLignes()) {
            if (l.getProduit().getIdProduit() == p.getIdProduit()) {
                l.setQuantite(l.getQuantite() + qte);
                trouve = true;
                break;
            }
        }
        if (!trouve) {
            panier.getLignes().add(new LigneVente(0, p, qte, p.getPrixVente()));
        }
        txtQuantite.setText("");
        rafraichir();
    }

    private void retirer() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez une ligne du panier.");
            return;
        }
        panier.getLignes().remove(row);
        rafraichir();
    }

    private void rafraichir() {
        model.setRowCount(0);
        for (LigneVente l : panier.getLignes()) {
            model.addRow(new Object[]{l.getProduit().getNom(), l.getPrixUnitaire(),
                    l.getQuantite(), l.sousTotal()});
        }
        lblTotal.setText("Total : " + panier.calculerTotal() + " DA");
    }

    private void valider() {
        panier.setCaissier(caissier);
        try {
            int idVente = venteService.enregistrerVente(panier);
            afficherTicket(venteService.trouverParId(idVente));
            panier = new Vente();
            rafraichir();
        } catch (IllegalArgumentException ex) {
            // Règle de gestion : stock insuffisant, panier vide...
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Vente refusée", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }

    private void afficherTicket(Vente v) {
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        StringBuilder sb = new StringBuilder();
        sb.append("===== TICKET DE CAISSE =====\n");
        sb.append("Vente n° ").append(v.getIdVente()).append("\n");
        sb.append("Date : ").append(f.format(v.getDateVente())).append("\n");
        sb.append("Caissier : ").append(v.getCaissier()).append("\n");
        sb.append("----------------------------\n");
        for (LigneVente l : v.getLignes()) {
            sb.append(l.getProduit().getNom()).append("  ")
              .append(l.getQuantite()).append(" x ").append(l.getPrixUnitaire())
              .append(" = ").append(l.sousTotal()).append("\n");
        }
        sb.append("----------------------------\n");
        sb.append("TOTAL : ").append(v.calculerTotal()).append(" DA\n");

        JTextArea zone = new JTextArea(sb.toString());
        zone.setEditable(false);
        zone.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JOptionPane.showMessageDialog(this, new JScrollPane(zone),
                "Ticket de caisse", JOptionPane.PLAIN_MESSAGE);
    }
}
