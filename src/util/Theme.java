package util;

import javax.swing.*;
import java.awt.Color;

public class Theme {
    // Valeurs RGB approchées de Pantone 685 et Pantone 688
    public static final Color PANTONE_685 = new Color(176, 98, 134);
    public static final Color PANTONE_688 = new Color(184, 130, 168);

    // Les noms restent les mêmes pour ne pas modifier les autres fichiers
    public static final Color ENTETE       = PANTONE_685;               // menu, bandeaux
    public static final Color ROSE_VINTAGE = PANTONE_688;               // barre du haut, survol, boutons
    public static final Color ROSE_POUDRE  = new Color(233, 211, 225);  // bordures claires
    public static final Color FOND         = new Color(248, 240, 245);  // fond des fenêtres
    public static final Color TEXTE        = new Color(74, 46, 63);     // texte foncé

    public static void appliquer() {
        UIManager.put("control", FOND);
        UIManager.put("nimbusBase", PANTONE_685);
        UIManager.put("nimbusBlueGrey", ROSE_POUDRE);
        UIManager.put("nimbusSelectionBackground", PANTONE_688);
        UIManager.put("nimbusFocus", PANTONE_688);
        UIManager.put("nimbusLightBackground", Color.WHITE);
        UIManager.put("text", TEXTE);
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // style par défaut si Nimbus n'est pas disponible
        }
    }
}
