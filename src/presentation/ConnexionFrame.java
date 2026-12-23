package presentation;

import metier.CaissierService;
import modele.Caissier;
import util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class ConnexionFrame extends JFrame {
    private JTextField txtIdentifiant = new JTextField(18);
    private JTextField txtNom = new JTextField(18);
    private JPasswordField txtMotDePasse = new JPasswordField(18);
    private JButton btnConnexion = new JButton("Se connecter");
    private CaissierService caissierService = new CaissierService();

    public ConnexionFrame() {
        setTitle("Connexion");
        setSize(380, 280);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel titre = new JLabel("Connexion", SwingConstants.CENTER);
        titre.setOpaque(true);
        titre.setBackground(Theme.ENTETE);
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        titre.setBorder(new EmptyBorder(12, 10, 12, 10));

        JPanel champs = new JPanel(new GridLayout(3, 2, 8, 12));
        champs.setBorder(new EmptyBorder(15, 20, 5, 20));
        champs.add(new JLabel("Email / Téléphone :"));
        champs.add(txtIdentifiant);
        champs.add(new JLabel("Nom :"));
        champs.add(txtNom);
        champs.add(new JLabel("Mot de passe :"));
        champs.add(txtMotDePasse);

        JPanel bas = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnConnexion.setPreferredSize(new Dimension(140, 30));
        bas.add(btnConnexion);

        add(titre, BorderLayout.NORTH);
        add(champs, BorderLayout.CENTER);
        add(bas, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(btnConnexion);
        btnConnexion.addActionListener(e -> seConnecter());
    }

    private void seConnecter() {
        String identifiant = txtIdentifiant.getText().trim();
        String nom = txtNom.getText().trim();
        String mdp = new String(txtMotDePasse.getPassword());

        if (identifiant.isEmpty() || nom.isEmpty() || mdp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Remplissez les trois champs.");
            return;
        }
        try {
            Caissier c = caissierService.authentifier(identifiant, nom, mdp);
            if (c == null) {
                JOptionPane.showMessageDialog(this, "Identifiants incorrects.",
                        "Connexion refusée", JOptionPane.WARNING_MESSAGE);
                txtMotDePasse.setText("");
                return;
            }
            new TableauBordFrame(c).setVisible(true);
            dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }
}
