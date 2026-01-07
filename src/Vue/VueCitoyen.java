package Vue; 
import javax.swing.*;

import Model.Mairie;

import java.awt.* ;
import Controleur.ClickRetour ;

public class VueCitoyen extends JFrame {
    JLabel aff ; 
    JLabel liste ; 
    Mairie m ; 
    JButton retour = new JButton("Retour") ; 
    public VueCitoyen(Mairie ma){
        m = ma ; 
        ///titre 
        aff = new JLabel("Liste des Citoyens") ; 
        aff.setHorizontalAlignment(SwingConstants.CENTER); //cnetrer le titre au milieu horizontalement 
        aff.setForeground(Color.WHITE);
        aff.setFont(new Font("sérif",Font.BOLD,20)) ; 


        //int ligne = m.list_Cit.size() ; 
        GridLayout sp1 = new GridLayout(3,1) ; 
        JPanel principal = new JPanel();
        //j'ai creé un panel pour le titre pour pouvoir mettre le background du titre en bleue et pas le retse 
        JPanel affpanel = new JPanel();
        affpanel.setBackground(Color.CYAN);
        principal.setLayout(sp1) ; 
        affpanel.add(aff) ; 
        principal.add(affpanel) ;
        getContentPane().add(principal) ; 
        
        ////afficher la liste 
         liste = new JLabel(m.ToString()) ;
        principal.add(liste) ; 

        //ajouter le boutton 
        retour.setBackground(Color.RED);
        retour.setForeground(Color.WHITE) ;
        principal.add(retour);



        //Ecouteur pour le contoleur ClickRetour 
        ClickRetour ListenerRetour = new ClickRetour(this);
        retour.addActionListener(ListenerRetour);
    

        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        //this.pack();
        this.show() ; 
        this.setResizable(true);
        }
    
}
