package presentation;

import metier.CaissierService;
import modele.Caissier;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class CaissierFrame extends JFrame {
    private CaissierService service = new CaissierService();
    private DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Nom", "Prénom", "Téléphone", "Email"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private JTable table = new JTable(model);
    private JTextField txtNom = new JTextField(15);
    private JTextField txtPrenom = new JTextField(15);
    private JTextField txtTelephone = new JTextField(15);
    private JTextField txtEmail = new JTextField(15);
    private JPasswordField txtMotDePasse = new JPasswordField(15);

    public CaissierFrame() {
        setTitle("Gestion des caissiers");
        setSize(650, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel champs = new JPanel(new GridLayout(5, 2, 5, 5));
        champs.add(new JLabel("Nom :"));
        champs.add(txtNom);
        champs.add(new JLabel("Prénom :"));
        champs.add(txtPrenom);
        champs.add(new JLabel("Téléphone :"));
        champs.add(txtTelephone);
        champs.add(new JLabel("Email :"));
        champs.add(txtEmail);
        champs.add(new JLabel("Mot de passe :"));
        champs.add(txtMotDePasse);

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
                txtPrenom.setText(valeur(row, 2));
                txtTelephone.setText(valeur(row, 3));
                txtEmail.setText(valeur(row, 4));
                txtMotDePasse.setText("");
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
            for (Caissier c : service.lister()) {
                model.addRow(new Object[]{c.getIdCaissier(), c.getNom(),
                        c.getPrenom(), c.getTelephone(), c.getEmail()});
            }
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private boolean formulaireValide(boolean motDePasseObligatoire) {
        if (txtNom.getText().trim().isEmpty() || txtPrenom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le nom et le prénom sont obligatoires.");
            return false;
        }
        if (txtEmail.getText().trim().isEmpty() && txtTelephone.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Saisissez au moins un email ou un téléphone.");
            return false;
        }
        if (motDePasseObligatoire && txtMotDePasse.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Le mot de passe est obligatoire.");
            return false;
        }
        return true;
    }

    private Caissier lireFormulaire(int id) {
        String email = txtEmail.getText().trim();
        String tel = txtTelephone.getText().trim();
        return new Caissier(id, txtNom.getText().trim(), txtPrenom.getText().trim(),
                tel.isEmpty() ? null : tel, email.isEmpty() ? null : email,
                new String(txtMotDePasse.getPassword()));
    }

    private void vider() {
        txtNom.setText("");
        txtPrenom.setText("");
        txtTelephone.setText("");
        txtEmail.setText("");
        txtMotDePasse.setText("");
    }

    private void ajouter() {
        if (!formulaireValide(true)) return;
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
            JOptionPane.showMessageDialog(this, "Sélectionnez un caissier dans le tableau.");
            return;
        }
        if (!formulaireValide(false)) return;
        try {
            service.modifier(lireFormulaire((int) model.getValueAt(row, 0)));
            vider();
            charger();
        } catch (SQLException ex) {
            erreur(ex);
        }
    }

    private void supprimer() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un caissier dans le tableau.");
            return;
        }
        try {
            service.supprimer((int) model.getValueAt(row, 0));
            vider();
            charger();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Suppression impossible (caissier ayant déjà des ventes ?) : " + ex.getMessage());
        }
    }

    private void erreur(SQLException ex) {
        JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
    }
}
