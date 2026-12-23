package presentation;

import metier.CategorieService;
import modele.Categorie;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class CategorieFrame extends JFrame {
    private CategorieService service = new CategorieService();
    private DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Libellé"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private JTable table = new JTable(model);
    private JTextField txtLibelle = new JTextField(15);

    public CategorieFrame() {
        setTitle("Gestion des catégories");
        setSize(500, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel haut = new JPanel();
        haut.add(new JLabel("Libellé :"));
        haut.add(txtLibelle);
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");
        haut.add(btnAjouter);
        haut.add(btnModifier);
        haut.add(btnSupprimer);

        add(haut, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAjouter.addActionListener(e -> ajouter());
        btnModifier.addActionListener(e -> modifier());
        btnSupprimer.addActionListener(e -> supprimer());
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtLibelle.setText(model.getValueAt(row, 1).toString());
            }
        });

        charger();
    }

    private void charger() {
        model.setRowCount(0);
        try {
            for (Categorie c : service.lister()) {
                model.addRow(new Object[]{c.getIdCategorie(), c.getLibelle()});
            }
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void ajouter() {
        if (txtLibelle.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le libellé est obligatoire.");
            return;
        }
        try {
            service.ajouter(new Categorie(0, txtLibelle.getText().trim()));
            txtLibelle.setText("");
            charger();
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void modifier() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez une catégorie dans le tableau.");
            return;
        }
        if (txtLibelle.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le libellé est obligatoire.");
            return;
        }
        try {
            int id = (int) model.getValueAt(row, 0);
            service.modifier(new Categorie(id, txtLibelle.getText().trim()));
            charger();
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void supprimer() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez une catégorie dans le tableau.");
            return;
        }
        try {
            service.supprimer((int) model.getValueAt(row, 0));
            txtLibelle.setText("");
            charger();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Suppression impossible (catégorie utilisée par des produits ?) : " + ex.getMessage());
        }
    }

    private void erreur(SQLException ex) {
        JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
    }
}
