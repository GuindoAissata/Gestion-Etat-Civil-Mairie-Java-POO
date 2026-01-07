package Vue;
import javax.swing.*;

import Controleur.ClickRetour;
import Controleur.ClickSaisiCit;
import Model.Mairie;


import java.awt.*;

public class VueSaisieCit extends JFrame {
    // dès qu'on appuie sur ajout Citoyen il faut qu'il se crée bun new citoyen et on fait en même 
//temps un jaoutcitoyen de ce dernier dans la liste des cit dans mairie 
    JLabel aff ; 
    JLabel n ; 
    JLabel p ; 
    JLabel sex ; 
    JLabel dat ; 
    JLabel  pre_p ; 
    JLabel pre_m ; 
    JLabel no_m ; 
    JLabel vil ; 
    JTextField nom = new JTextField("") ; 
    JTextField prenom = new JTextField("") ; 
    JTextField sexe = new JTextField("");
    JTextField date = new JTextField("") ; 
    JTextField prenom_pere = new JTextField("");
    JTextField prenom_mere = new JTextField("");
    JTextField nom_mere = new JTextField("");
    JTextField ville = new JTextField("");

    JButton ajouter = new JButton("Ajouter") ; 
    JButton retour = new JButton("Retour") ;
    Mairie m ; 
    public VueSaisieCit(Mairie ma){
        m = ma ; 

/////titre 
        aff= new JLabel("Citoyen");
        aff.setHorizontalAlignment(SwingConstants.CENTER);
        aff.setForeground(Color.WHITE);
        aff.setFont(new Font("sérif",Font.BOLD,20)) ; 
        GridLayout sp1 = new GridLayout(10,1) ; 
        JPanel principal = new JPanel();
        principal.setBackground(Color.CYAN);
        principal.setLayout(sp1);
        principal.add(aff) ; 
        getContentPane().add(principal) ; 

        ////sous tittre
        
        GridLayout sp2 = new GridLayout(1,1);
    
        p = new JLabel("prenom");
        n = new JLabel("Nom");
        sex = new JLabel("Sexe(F/M)") ; 
        dat = new JLabel("Date Naissance (jj/mm/aaaa)") ; 
        pre_p = new JLabel("Prenom Pere") ; 
        pre_m = new JLabel("Prenom mere") ; 
        no_m  = new JLabel("Nom mere") ; 
        vil = new JLabel("Ville de Naissance") ; 
        
        JPanel panelprenom = new JPanel();
        panelprenom.setLayout(sp2);
        panelprenom.add(p);
        panelprenom.add(prenom) ;

        JPanel panelnom = new JPanel();
        panelnom.setLayout(sp2);
        panelnom.add(n);
        panelnom.add(nom) ; 

        JPanel panelsexe = new JPanel();
        panelsexe.setLayout(sp2);
        panelsexe.add(sex);
        panelsexe.add(sexe);

        JPanel paneldate = new JPanel();
        paneldate.setLayout(sp2);
        paneldate.add(dat);
        paneldate.add(date);

        JPanel panelpere = new JPanel();
        panelpere.setLayout(sp2);
        panelpere.add(pre_p);
        panelpere.add(prenom_pere);

        JPanel panelmere_p = new JPanel();
        panelmere_p.setLayout(sp2);
        panelmere_p.add(pre_m);
        panelmere_p.add(prenom_mere);

        JPanel panelmere_n = new JPanel();
        panelmere_n.setLayout(sp2);
        panelmere_n.add(no_m);
        panelmere_n.add(nom_mere);

        JPanel panelville = new JPanel();
        panelville.setLayout(sp2);
        panelville.add(vil);
        panelville.add(ville);

        ///corps 
        principal.add(panelprenom);
        principal.add(panelnom);
        principal.add(panelsexe); 
        principal.add(paneldate) ; 
        principal.add(panelpere);
        principal.add(panelmere_p); 
        principal.add(panelmere_n) ; 
        principal.add(panelville) ; 

        // ajouter le bouton 
        ajouter.setBackground(Color.RED);
        ajouter.setForeground(Color.WHITE);
        retour.setBackground(Color.RED);
        retour.setForeground(Color.WHITE);
        JPanel panelbouton = new JPanel() ; 
        panelbouton.setLayout(sp2);
        panelbouton.add(ajouter) ; 
        panelbouton.add(retour) ; 
        principal.add(panelbouton) ; 


        /// Ecouteur pour ClickSaisiCit 
        ClickSaisiCit Listenerajouter = new ClickSaisiCit(prenom,nom,sexe,date,prenom_pere,prenom_mere,nom_mere,ville ,ma,this) ; 
        ajouter.addActionListener(Listenerajouter);

        /// ecouteur pour le controleur retour 
         ClickRetour ListenerRetour = new  ClickRetour(this) ; 
         retour.addActionListener(ListenerRetour);


        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
       // this.pack();
        this.show();
        this.setResizable(true);



    }

    
}
