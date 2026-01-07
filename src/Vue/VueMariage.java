
package Vue;

import java.awt.*;
import java.awt.event.ActionListener;

import javax.swing.*;

import Controleur.ClickMarier;
import Controleur.ClickRetour;
import Model.Mairie;

public class VueMariage extends JFrame {
    // dans cit on doit enlever id et faire en sorte qu'il s'incremente
    // automatiquement
    // à chaque création de citoyen
    JLabel Mr;
    JLabel Mme;
    JLabel date;
    JLabel titre;
    JTextField MonsieurId = new JTextField("");
    JTextField MadameId = new JTextField("");
    JTextField dateMar = new JTextField("");

    JButton Marier = new JButton("MARIER!");
    JButton retour = new JButton("Retour") ; 
    Mairie m;

    public VueMariage(Mairie ma) {
        m = ma;
        ///// //titre
        titre = new JLabel("AJOUTER MARIAGE");
        titre.setHorizontalAlignment(SwingConstants.CENTER);
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("sérif", Font.BOLD, 20));
        JPanel principal = new JPanel();
        principal.setBackground(Color.CYAN);
        principal.add(titre);

        ////// //corps(couleur et grilles)

        GridLayout sp1 = new GridLayout(5, 1);

        

        principal.setLayout(sp1);
        /// sous titre

        // pour diviser le mini panel en deux colonne pouvoir mettre le titre d'un coté et le TextFirld de l'autre
        GridLayout sp2 = new GridLayout(1, 1); 
        Mr = new JLabel("ID Monsieur ");
        Mme = new JLabel("ID Madame ");
        date = new JLabel("Date Mariage(jj/mm/aaaa) ");
        JPanel panelmr = new JPanel();
        panelmr.setLayout(sp2);
        panelmr.add(Mr);
        panelmr.add(MonsieurId);

        JPanel panelmme = new JPanel();
        panelmme.setLayout(sp2);
        panelmme.add(Mme);
        panelmme.add(MadameId);

        JPanel paneldate = new JPanel();
        paneldate.setLayout(sp2);
        paneldate.add(date);
        paneldate.add(dateMar);

        //// suite corps(boutons)
        getContentPane().add(principal);
        Marier.setBackground(Color.RED);
        Marier.setForeground(Color.WHITE);
        retour.setBackground(Color.RED);
        retour.setForeground(Color.WHITE);
        JPanel panelbouton = new JPanel() ; 
        panelbouton.setLayout(sp2);
        panelbouton.add(Marier) ; 
        panelbouton.add(retour) ; 

        /// ajout dans le panel principal 

        principal.add(panelmr);
        principal.add(panelmme);
        principal.add(paneldate);
        principal.add(panelbouton);
    
        ////ecouteur ClickMariage 
        ActionListener ListenerDiv = new ClickMarier( MonsieurId, MadameId,dateMar , ma , this ) ; 
        Marier.addActionListener(ListenerDiv);

        /// ecouteur pour le controleur retour 
         ClickRetour ListenerRetour = new  ClickRetour(this) ; 
         retour.addActionListener(ListenerRetour);

        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        //this.pack();
        this.show();
        this.setResizable(true);

    }

}
