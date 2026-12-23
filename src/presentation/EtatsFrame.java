package presentation;

import metier.ProduitService;
import metier.VenteService;
import modele.LigneVente;
import modele.Produit;
import modele.Vente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class EtatsFrame extends JFrame {
    private ProduitService produitService = new ProduitService();
    private VenteService venteService = new VenteService();

    // Onglet 1 : produits sous le seuil
    private DefaultTableModel modelAlerte = new DefaultTableModel(
            new Object[]{"ID", "Nom", "Stock", "Seuil", "Fournisseur"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };

    // Onglet 2 : total d'une journée
    private JTextField txtJour = new JTextField(10);
    private JLabel lblTotalJour = new JLabel(" ");

    // Onglet 3 : ticket d'une vente
    private JTextField txtNumVente = new JTextField(8);
    private JTextArea zoneTicket = new JTextArea();

    public EtatsFrame() {
        setTitle("États de sortie");
        setSize(650, 450);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane onglets = new JTabbedPane();
        onglets.addTab("Produits sous le seuil", creerOngletAlerte());
        onglets.addTab("Total des ventes d'une journée", creerOngletJour());
        onglets.addTab("Ticket d'une vente", creerOngletTicket());
        add(onglets);

        chargerAlerte();
    }

    
    private JPanel creerOngletAlerte() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        JButton btnActualiser = new JButton("Actualiser");
        btnActualiser.addActionListener(e -> chargerAlerte());
        p.add(btnActualiser, BorderLayout.NORTH);
        p.add(new JScrollPane(new JTable(modelAlerte)), BorderLayout.CENTER);
        return p;
    }

    private void chargerAlerte() {
        modelAlerte.setRowCount(0);
        try {
            for (Produit pr : produitService.listerSousSeuil()) {
                modelAlerte.addRow(new Object[]{pr.getIdProduit(), pr.getNom(),
                        pr.getQuantiteStock(), pr.getSeuilAlerte(), pr.getFournisseur()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }

   
    private JPanel creerOngletJour() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        JPanel haut = new JPanel();
        haut.add(new JLabel("Date (jj/mm/aaaa) :"));
        txtJour.setText(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
        haut.add(txtJour);
        JButton btnCalculer = new JButton("Calculer");
        btnCalculer.addActionListener(e -> calculerJour());
        haut.add(btnCalculer);

        lblTotalJour.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        lblTotalJour.setHorizontalAlignment(SwingConstants.CENTER);

        p.add(haut, BorderLayout.NORTH);
        p.add(lblTotalJour, BorderLayout.CENTER);
        return p;
    }

    private void calculerJour() {
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
        f.setLenient(false);
        try {
            Date jour = f.parse(txtJour.getText().trim());
            double total = venteService.totalDuJour(jour);
            lblTotalJour.setText("Total des ventes du " + f.format(jour) + " : " + total + " DA");
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Date invalide. Format attendu : jj/mm/aaaa");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }

    
    private JPanel creerOngletTicket() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        JPanel haut = new JPanel();
        haut.add(new JLabel("N° de vente :"));
        haut.add(txtNumVente);
        JButton btnAfficher = new JButton("Afficher le ticket");
        btnAfficher.addActionListener(e -> afficherTicket());
        haut.add(btnAfficher);

        zoneTicket.setEditable(false);
        zoneTicket.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        p.add(haut, BorderLayout.NORTH);
        p.add(new JScrollPane(zoneTicket), BorderLayout.CENTER);
        return p;
    }

    private void afficherTicket() {
        try {
            int id = Integer.parseInt(txtNumVente.getText().trim());
            Vente v = venteService.trouverParId(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Aucune vente avec ce numéro.");
                return;
            }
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
            zoneTicket.setText(sb.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Le numéro de vente doit être un nombre entier.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }
}
