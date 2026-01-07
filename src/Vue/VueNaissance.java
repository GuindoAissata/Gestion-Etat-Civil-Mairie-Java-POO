package Vue;
import javax.swing.* ;

import Controleur.ClickNaissance;
import Controleur.ClickRetour;
import Model.Mairie;

import java.awt.* ; 
public class VueNaissance  extends JFrame{
    //dans cit on doit enlever id et faire en sorte qu'il s'incremente automatiquement
    //à chaque création de citoyen 
    JLabel aff ; 
    JLabel mam ;
    JLabel pap ; 
    JLabel n ; 
    JLabel pre ;
    JLabel sex ; 
    JLabel dat ; 
    JTextField maman = new JTextField("") ; 
    JTextField papa = new JTextField("") ; 
    JTextField date = new JTextField("") ; 
    JTextField nom = new JTextField("") ; 
    JTextField prenom = new JTextField("");
    JTextField sexe = new JTextField("") ; 

    JButton Enregistrer = new JButton("Enregistrer") ; 
    JButton retour = new JButton("Retour") ;
    Mairie m ; 

    public VueNaissance (Mairie ma){
        m = ma ; 
       ///// //titre 
        aff = new JLabel("NAISSANCE") ; 
        aff.setHorizontalAlignment(SwingConstants.CENTER);
        aff.setForeground(Color.WHITE);
        aff.setFont(new Font("sérif",Font.BOLD ,20)) ; 
        JPanel principal = new JPanel();
        principal.setBackground(Color.CYAN);
        principal.add(aff) ; 

        

       ////// //corps 

        GridLayout sp1 = new GridLayout(8,1) ; 
    
      ///sous titre 

      //pour diviser le mini panel en deux colonne pouvoir mettre le titre d'un coté et le TextFirld de l'autre
        GridLayout sp2 = new GridLayout(1,1); 
        mam = new JLabel("ID Maman") ; 
        pap = new JLabel("ID Papa") ; 
        dat = new JLabel("Date de Naissance(jj/mm/aaaa)") ;
        sex = new JLabel("Sexe(M/F)");
        n = new JLabel("Nom") ; 
        pre = new JLabel ("Prenom") ; 

        JPanel panelma = new JPanel() ;
        panelma.setLayout(sp2) ; 
        panelma.add(mam) ; 
        panelma.add(maman);

        JPanel panelpa = new JPanel() ; 
        panelpa.setLayout(sp2);
        panelpa.add(pap);
        panelpa.add(papa); 

        JPanel paneldate = new JPanel();
        paneldate.setLayout(sp2) ; 
        paneldate.add(dat) ; 
        paneldate.add(date) ; 

        JPanel panelprenom = new JPanel();
        panelprenom.setLayout(sp2);
        panelprenom.add(pre);
        panelprenom.add(prenom) ;

        JPanel panelnom = new JPanel();
        panelnom.setLayout(sp2);
        panelnom.add(n) ; 
        panelnom.add(nom);



        JPanel panelsex = new JPanel();
        panelsex.setLayout(sp2);
        panelsex.add(sex) ; 
        panelsex.add(sexe);

        
        


        ////suite corps 
        getContentPane().add(principal) ; 
        Enregistrer.setBackground(Color.RED);
        Enregistrer.setForeground(Color.WHITE);
        retour.setBackground(Color.RED);
        retour.setForeground(Color.WHITE);
        JPanel panelbouton = new JPanel() ; 
        panelbouton.setLayout(sp2);
        panelbouton.add(Enregistrer) ; 
        panelbouton.add(retour) ; 

        principal.setLayout(sp1);
        principal.add(panelma) ; 
        principal.add(panelpa);
        principal.add(paneldate);
        principal.add(panelprenom);
        principal.add(panelnom) ; 
        principal.add(panelsex) ; 
        principal.add(panelbouton) ; 

        //ecouteur pour ClickNaissance 
        ClickNaissance ListenerNaissance = new ClickNaissance(maman,papa,date,prenom,nom,sexe,ma,this) ; 
        Enregistrer.addActionListener(ListenerNaissance);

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
