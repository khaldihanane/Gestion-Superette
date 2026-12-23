package presentation;

import metier.ProduitService;
import metier.VenteService;
import modele.Caissier;
import modele.Produit;
import util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.Date;

public class TableauBordFrame extends JFrame {
    private Caissier caissier;
    private ProduitService produitService = new ProduitService();
    private VenteService venteService = new VenteService();

    private JLabel lblTotal = new JLabel("0.0 DA");
    private JLabel lblAlerte = new JLabel("0");
    private DefaultTableModel modelAlerte = new DefaultTableModel(
            new Object[]{"Produit", "Stock", "Seuil", "Fournisseur"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };

    public TableauBordFrame(Caissier caissier) {
        this.caissier = caissier;
        setTitle("Supérette -Tableau de bord ");
        setSize(900, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(creerBarreHaut(), BorderLayout.NORTH);
        add(creerMenu(), BorderLayout.WEST);
        add(creerContenu(), BorderLayout.CENTER);

        // Met à jour les chiffres quand on revient sur cette fenêtre
        addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowGainedFocus(WindowEvent e) { actualiser(); }
        });

        actualiser();
    }

    // ---------- Barre du haut ----------
    private JPanel creerBarreHaut() {
        JPanel barre = new JPanel(new BorderLayout());
        barre.setBackground(Theme.ROSE_VINTAGE);
        barre.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel titre = new JLabel("Supérette");
        titre.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        titre.setForeground(Color.WHITE);

        JLabel user = new JLabel("Connecté : " + caissier.getNom() + " " + caissier.getPrenom());
        user.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        user.setForeground(Color.WHITE);

        barre.add(titre, BorderLayout.WEST);
        barre.add(user, BorderLayout.EAST);
        return barre;
    }

    // ---------- Menu à gauche ----------
    private JPanel creerMenu() {
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(Theme.ENTETE);
        menu.setPreferredSize(new Dimension(210, 0));
        menu.setBorder(new EmptyBorder(15, 0, 15, 0));

        JLabel logo = new JLabel("Tableau de bord");
        logo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        logo.setForeground(Color.WHITE);
        logo.setBorder(new EmptyBorder(5, 20, 20, 20));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        menu.add(logo);

        
        menu.add(itemMenu("Nouvelle vente", () -> new VenteFrame(caissier).setVisible(true)));
        menu.add(itemMenu("Approvisionnements", () -> new ApprovisionnementFrame().setVisible(true)));
        menu.add(itemMenu("Produits", () -> new ProduitFrame().setVisible(true)));
        menu.add(itemMenu("Catégories", () -> new CategorieFrame().setVisible(true)));
        menu.add(itemMenu("Fournisseurs", () -> new FournisseurFrame().setVisible(true)));
        menu.add(itemMenu("Caissiers", () -> new CaissierFrame().setVisible(true)));
        menu.add(itemMenu("États de sortie", () -> new EtatsFrame().setVisible(true)));

        menu.add(Box.createVerticalGlue());
        menu.add(itemMenu("Déconnexion", () -> {
            dispose();
            new ConnexionFrame().setVisible(true);
        }));
        return menu;
    }

    private JLabel itemMenu(String texte, Runnable action) {
        JLabel item = new JLabel(texte);
        item.setOpaque(true);
        item.setBackground(Theme.ENTETE);
        item.setForeground(Color.WHITE);
        item.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        item.setBorder(new EmptyBorder(12, 20, 12, 20));
        item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        item.setAlignmentX(Component.LEFT_ALIGNMENT);
        item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { item.setBackground(Theme.ROSE_VINTAGE); }
            @Override
            public void mouseExited(MouseEvent e) { item.setBackground(Theme.ENTETE); }
            @Override
            public void mouseClicked(MouseEvent e) { action.run(); }
        });
        return item;
    }

    // ---------- Contenu central ----------
    private JPanel creerContenu() {
        JPanel contenu = new JPanel(new BorderLayout(15, 15));
        contenu.setBackground(Theme.FOND);
        contenu.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel cartes = new JPanel(new GridLayout(1, 2, 15, 0));
        cartes.setOpaque(false);
        cartes.add(carte("Ventes du jour", lblTotal));
        cartes.add(carte("Produits sous le seuil", lblAlerte));

        JPanel liste = new JPanel(new BorderLayout(0, 8));
        liste.setOpaque(false);
        JLabel titreListe = new JLabel("Produits à réapprovisionner");
        titreListe.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        titreListe.setForeground(Theme.TEXTE);
        liste.add(titreListe, BorderLayout.NORTH);
        liste.add(new JScrollPane(new JTable(modelAlerte)), BorderLayout.CENTER);

        contenu.add(cartes, BorderLayout.NORTH);
        contenu.add(liste, BorderLayout.CENTER);
        return contenu;
    }

    private JPanel carte(String titre, JLabel valeur) {
        JPanel c = new JPanel(new BorderLayout(0, 8));
        c.setBackground(Color.WHITE);
        c.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.ROSE_POUDRE, 2),
                new EmptyBorder(15, 18, 15, 18)));

        JLabel lblTitre = new JLabel(titre);
        lblTitre.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        lblTitre.setForeground(Theme.TEXTE);

        valeur.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        valeur.setForeground(Theme.ENTETE);

        c.add(lblTitre, BorderLayout.NORTH);
        c.add(valeur, BorderLayout.CENTER);
        return c;
    }

    // ---------- Données ----------
    private void actualiser() {
        try {
            lblTotal.setText(venteService.totalDuJour(new Date()) + " DA");

            modelAlerte.setRowCount(0);
            int nb = 0;
            for (Produit p : produitService.listerSousSeuil()) {
                modelAlerte.addRow(new Object[]{p.getNom(), p.getQuantiteStock(),
                        p.getSeuilAlerte(), p.getFournisseur()});
                nb++;
            }
            lblAlerte.setText(String.valueOf(nb));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
        }
    }
}
