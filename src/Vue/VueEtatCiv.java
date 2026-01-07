package Vue;

//package vue;

import java.awt.*;

import javax.swing.*;

import Controleur.ClickEntrer;
import Controleur.ClickRetour;
import Model.Mairie;

////import modele.Mairie;

public class VueEtatCiv extends JFrame {
    // dans cit on doit enlever id et faire en sorte qu'il s'incremente
    // automatiquement
    // à chaque création de citoyen
    JLabel idtitre ; 
    JLabel titre;
    JTextField id = new JTextField("");

    JButton entrer = new JButton("Entrer");
    JButton retour = new JButton("Retour") ; 
    Mairie ma;

    public VueEtatCiv(Mairie m) {
        ma = m;
        ///// //titre
        titre = new JLabel("ETAT CIVIL");
        titre.setHorizontalAlignment(SwingConstants.CENTER);
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("sérif", Font.BOLD, 20));
        JPanel principal = new JPanel();
        principal.setBackground(Color.CYAN);
        principal.add(titre, BorderLayout.CENTER);

        ////// //corps

        GridLayout sp1 = new GridLayout(3, 1);
        
        principal.setLayout(sp1);
        /// sous titre
        GridLayout sp2 = new GridLayout(1, 1); // pour diviser le mini panel en deux colonne pouvoir mettre le  d'un coté et le TextFirld de l'autre
        idtitre = new JLabel("ID");

        JPanel panelid= new JPanel();
        panelid.setLayout(sp2);
        panelid.add(idtitre);
        panelid.add(id);

        //// suite corps(boutons)
        getContentPane().add(principal);
        entrer.setBackground(Color.RED);
        entrer.setForeground(Color.WHITE);
        retour.setBackground(Color.RED);
        retour.setForeground(Color.WHITE);
        JPanel panelbouton = new JPanel() ; 
        panelbouton.setLayout(sp2);
        panelbouton.add(entrer) ; 
        panelbouton.add(retour) ; 

        principal.add(panelid);
        principal.add(panelbouton);

        // Ecouteur Entrer
       // new VueCivil(m) ; 
        ClickEntrer Listenerentrer = new ClickEntrer(id,m,this) ; 
       entrer.addActionListener(Listenerentrer);

       //Ecouteur pour retour
       ClickRetour ListenerRetour = new  ClickRetour(this) ; 
       retour.addActionListener(ListenerRetour);

       this.setSize(600, 400);
       this.setLocationRelativeTo(null);
       //this.pack();
        this.show();
        this.setResizable(true);

    }

   
}
