package Vue;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import Controleur.ClickRetour;
import Model.Mairie;

public class VueErreurMarier extends JFrame {
    JLabel aff ; 
    JButton quitter = new JButton("Quitter") ;
    Mairie m ; 
    public VueErreurMarier(Mairie ma){
        m = ma ; 
        aff = new JLabel("Oops     Erreur : Personne déjà mariée ") ; 
        aff.setHorizontalAlignment(SwingConstants.CENTER) ; 
        GridLayout sp1 = new GridLayout(2,1);

        quitter.setBackground(Color.RED);
        quitter.setForeground(Color.WHITE);

        JPanel principal = new JPanel() ; 
        principal.setLayout(sp1);
        getContentPane().add(principal);

        principal.add(aff) ; 
        principal.add(quitter) ; 

        /// ecouteur pour le controleur quitter
         ClickRetour ListenerRetour = new  ClickRetour(this) ; 
         quitter.addActionListener(ListenerRetour);


        this.setSize(600,400);
        this.setLocationRelativeTo(null) ; 
        this.show();
        this.setResizable(true);
        
    }

    
}
