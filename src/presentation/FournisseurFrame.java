package presentation;

import metier.FournisseurService;
import modele.Fournisseur;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class FournisseurFrame extends JFrame {
    private FournisseurService service = new FournisseurService();
    private DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Nom", "Téléphone", "Email", "Adresse"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private JTable table = new JTable(model);
    private JTextField txtNom = new JTextField(15);
    private JTextField txtTelephone = new JTextField(15);
    private JTextField txtEmail = new JTextField(15);
    private JTextField txtAdresse = new JTextField(15);

    public FournisseurFrame() {
        setTitle("Gestion des fournisseurs");
        setSize(650, 450);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel champs = new JPanel(new GridLayout(4, 2, 5, 5));
        champs.add(new JLabel("Nom :"));
        champs.add(txtNom);
        champs.add(new JLabel("Téléphone :"));
        champs.add(txtTelephone);
        champs.add(new JLabel("Email :"));
        champs.add(txtEmail);
        champs.add(new JLabel("Adresse :"));
        champs.add(txtAdresse);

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
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtNom.setText(valeur(row, 1));
                txtTelephone.setText(valeur(row, 2));
                txtEmail.setText(valeur(row, 3));
                txtAdresse.setText(valeur(row, 4));
            }
        });

        charger();
    }

    private String valeur(int row, int col) {
        Object o = model.getValueAt(row, col);
        return o == null ? "" : o.toString();
    }

    private void charger() {
        model.setRowCount(0);
        try {
            for (Fournisseur f : service.lister()) {
                model.addRow(new Object[]{f.getIdFournisseur(), f.getNom(),
                        f.getTelephone(), f.getEmail(), f.getAdresse()});
            }
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private Fournisseur lireFormulaire(int id) {
        return new Fournisseur(id, txtNom.getText().trim(), txtTelephone.getText().trim(),
                txtEmail.getText().trim(), txtAdresse.getText().trim());
    }

    private void vider() {
        txtNom.setText("");
        txtTelephone.setText("");
        txtEmail.setText("");
        txtAdresse.setText("");
    }

    private void ajouter() {
        if (txtNom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le nom est obligatoire.");
            return;
        }
        try {
            service.ajouter(lireFormulaire(0));
            vider();
            charger();
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void modifier() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un fournisseur dans le tableau.");
            return;
        }
        if (txtNom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le nom est obligatoire.");
            return;
        }
        try {
            service.modifier(lireFormulaire((int) model.getValueAt(row, 0)));
            charger();
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void supprimer() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un fournisseur dans le tableau.");
            return;
        }
        try {
            service.supprimer((int) model.getValueAt(row, 0));
            vider();
            charger();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Suppression impossible (fournisseur utilisé par des produits ?) : " + ex.getMessage());
        }
    }

    private void erreur(SQLException ex) {
        JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
    }
}
