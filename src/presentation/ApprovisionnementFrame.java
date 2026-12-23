package presentation;

import metier.ApprovisionnementService;
import metier.ProduitService;
import modele.Approvisionnement;
import modele.Produit;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

public class ApprovisionnementFrame extends JFrame {
    private ApprovisionnementService service = new ApprovisionnementService();
    private ProduitService produitService = new ProduitService();

    private JComboBox<Produit> cmbProduit = new JComboBox<>();
    private JTextField txtQuantite = new JTextField(8);
    private DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Date", "Produit", "Quantité reçue"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private JTable table = new JTable(model);

    public ApprovisionnementFrame() {
        setTitle("Approvisionnements");
        setSize(600, 420);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel haut = new JPanel();
        haut.add(new JLabel("Produit :"));
        haut.add(cmbProduit);
        haut.add(new JLabel("Quantité reçue :"));
        haut.add(txtQuantite);
        JButton btnEnregistrer = new JButton("Enregistrer");
        haut.add(btnEnregistrer);

        add(haut, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnEnregistrer.addActionListener(e -> enregistrer());

        chargerProduits();
        charger();
    }

    private void chargerProduits() {
        try {
            for (Produit p : produitService.lister()) cmbProduit.addItem(p);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }

    private void charger() {
        model.setRowCount(0);
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        try {
            for (Approvisionnement a : service.lister()) {
                model.addRow(new Object[]{a.getIdAppro(), f.format(a.getDateAppro()),
                        a.getProduit().getNom(), a.getQuantite()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }

    private void enregistrer() {
        Produit p = (Produit) cmbProduit.getSelectedItem();
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Aucun produit disponible.");
            return;
        }
        try {
            int qte = Integer.parseInt(txtQuantite.getText().trim());
            service.approvisionner(p.getIdProduit(), qte);
            txtQuantite.setText("");
            charger();
            JOptionPane.showMessageDialog(this, "Approvisionnement enregistré.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La quantité doit être un nombre entier.");
        } catch (IllegalArgumentException ex) {
            // Règle de gestion : quantité positive
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Approvisionnement refusé", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }
}
