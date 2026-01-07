package Vue;

//package vue;

import java.awt.*;

import javax.swing.*;

import Controleur.ClickRetour;
import Model.Mairie;

//import modele.Mairie;

public class VueCivil extends JFrame {
    // dans cit on doit enlever id et faire en sorte qu'il s'incremente
    // automatiquement
    // à chaque création de citoyen
    JLabel titre;

    JLabel Nom;
    JLabel n;
    JLabel Prenom;
    JLabel p;
    JLabel dateNaisance;
    JLabel d;
    JLabel sexe;
    JLabel s;
    JLabel etat;
    JLabel e;
    JLabel id ; 
    JLabel i ; 
    JLabel coj ; 
    JLabel c ; 

    JButton retour = new JButton("Retour") ; 

    Mairie m;
    String iden ; 
    String pren ; 
    String no ; 
    String date ; 
    String sex ; 
    String etatciv ;
    String conjoint ;  
    public VueCivil(String atid , String atpre , String atnom , String atdate, String atsex ,String atetat , String atconj ,Mairie ma){ 
        m = ma;
        pren = atpre; 
        no = atnom ; 
        date = atdate ; 
        sex = atsex ; 
        etatciv = atetat ;
        conjoint = atconj ; 
        ///// //titre
        titre = new JLabel("Informations ");
        titre.setHorizontalAlignment(SwingConstants.CENTER);
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("sérif", Font.BOLD, 20));
        JPanel principal = new JPanel();
        principal.setBackground(Color.CYAN);
        principal.add(titre, BorderLayout.CENTER);

        ////// //corps

        GridLayout sp1 = new GridLayout(9, 2);

        principal.setLayout(sp1);
        /// sous titre
        // pour diviser le mini panel en deux colonne pouvoir mettre le titre d'un coté et le TextFirld de l'autre
        GridLayout sp2 = new GridLayout(1, 1); 
        Nom = new JLabel("Nom:");
        Prenom = new JLabel("Prénom:");
        dateNaisance = new JLabel("naissance:");
        sexe = new JLabel("Sexe:");
        etat = new JLabel("Etat:");
        id = new JLabel("id") ; 
        coj = new JLabel("conjoint") ; 

        
        i = new JLabel(atid) ; 
        p = new JLabel(atpre);
        n = new JLabel(atnom);
        d = new JLabel(atdate);
        s = new JLabel(atsex);
        e = new JLabel(atetat);
        c = new JLabel(atconj) ;

        JPanel panelid = new JPanel();
        panelid.setLayout(sp2);
        panelid.add(id);
        panelid.add(i);


        JPanel panelfrst = new JPanel();
        panelfrst.setLayout(sp2);
        panelfrst.add(Prenom);
        panelfrst.add(p);

        JPanel panelnom = new JPanel();
        panelnom.setLayout(sp2);
        panelnom.add(Nom);
        panelnom.add(n);


        JPanel panelnaiss = new JPanel();
        panelnaiss.setLayout(sp2);
        panelnaiss.add(dateNaisance);
        panelnaiss.add(d);

        JPanel panelsexe = new JPanel();
        panelsexe.setLayout(sp2);
        panelsexe.add(sexe);
        panelsexe.add(s);

        JPanel paneletat = new JPanel();
        paneletat.setLayout(sp2);
        paneletat.add(etat);
        paneletat.add(e);

        JPanel panelconj = new JPanel();
        panelconj.setLayout(sp2);
        panelconj.add(coj);
        panelconj.add(c);

        //// suite corps
        getContentPane().add(principal);

        principal.add(panelid) ; 
        principal.add(panelfrst);
        principal.add(panelnom);
        principal.add(panelnaiss);
        principal.add(panelsexe);
        principal.add(paneletat);
        principal.add(panelconj) ; 

        /// boutton 
        retour.setBackground(Color.RED);
        retour.setForeground(Color.WHITE);
        principal.add(retour) ; 

        ////Ecouteur pour le bouton retour qui fqit appel au controleur ClickRetour 
        ClickRetour ListenerRetour = new ClickRetour(this) ; 
        retour.addActionListener(ListenerRetour);
 
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        //this.pack();
        this.show();
        this.setResizable(true);
    }
}

