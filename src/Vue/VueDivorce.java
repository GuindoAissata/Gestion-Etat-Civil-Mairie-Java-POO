package Vue;

//package vue;

import java.awt.*;

import javax.swing.*;

import Controleur.ClickDivorcer;
import Controleur.ClickRetour;
import Model.Mairie;

//import modele.Mairie;

public class VueDivorce extends JFrame {
    // dans cit on doit enlever id et faire en sorte qu'il s'incremente
    // automatiquement
    // à chaque création de citoyen
    JLabel Mr;
    JLabel Mme;
    JLabel date;
    JLabel titre;
    JTextField Monsieur = new JTextField("");
    JTextField Madame = new JTextField("");
    JTextField dateDiv = new JTextField("");
    JButton Divorcer = new JButton("Divorcer!");
    JButton retour = new JButton("Retour") ; 
    Mairie m;

    public VueDivorce(Mairie ma) {
        m = ma;
        ///// //titre
        titre = new JLabel("AJOUTER DIVORCE");
        titre.setHorizontalAlignment(SwingConstants.CENTER);
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("sérif", Font.BOLD, 20));
        JPanel principal = new JPanel();
        principal.setBackground(Color.CYAN);
        principal.add(titre);

        ////// //corps

        GridLayout sp1 = new GridLayout(5, 1);


         principal.setLayout(sp1);
        /// sous titre

        // pour diviser le mini panel en deux colonne pouvoir mettre le titre d'un coté et le TextFirld de l'autre
        GridLayout sp2 = new GridLayout(1, 1); 
        Mr = new JLabel(" ID Monsieur");
        Mme = new JLabel(" ID Madame");
        date = new JLabel("Date Divorce(jj/mm/aaaa)");

        JPanel panelmr = new JPanel();
        panelmr.setLayout(sp2);
        panelmr.add(Mr);
        panelmr.add(Monsieur);

        JPanel panelmme = new JPanel();
        panelmme.setLayout(sp2);
        panelmme.add(Mme);
        panelmme.add(Madame);

        JPanel paneldate = new JPanel();
        paneldate.setLayout(sp2);
        paneldate.add(date);
        paneldate.add(dateDiv);

        //// suite corps
        getContentPane().add(principal);
        Divorcer.setBackground(Color.RED);
        Divorcer.setForeground(Color.WHITE);
        retour.setBackground(Color.RED);
        retour.setForeground(Color.WHITE);
        JPanel panelbouton = new JPanel() ; 
        panelbouton.setLayout(sp2);
        panelbouton.add(Divorcer) ; 
        panelbouton.add(retour) ; 


        principal.add(panelmr);
        principal.add(panelmme);
        principal.add(paneldate);
        principal.add(panelbouton);

        // Ecouteur pour ClickDivorcer 
        ClickDivorcer Listenerdivorcer = new ClickDivorcer(Monsieur,Madame,dateDiv,ma,this) ; 
        Divorcer.addActionListener(Listenerdivorcer);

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
