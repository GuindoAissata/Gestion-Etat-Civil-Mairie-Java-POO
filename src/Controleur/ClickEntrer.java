package Controleur;

import Model.Mairie;
import Vue.VueCivil;
import Vue.VueErreur;
import Model.Citoyen;

///Lien avec VueEtatCiv

import java.awt.event.* ;

import javax.swing.JTextField; 
import javax.swing.JFrame ; 

///Lien avec VueEtatCiv 
public class ClickEntrer implements ActionListener {
    JTextField id ; 
    //JLabel prenom ; 
   // JLabel nom ; 
    //JLabel date ; 
    //JLabel sexe ; 
    //JLabel etat ; 
    Mairie ma ; 
    JFrame fr ; 

    public ClickEntrer(JTextField i ,  Mairie m  , JFrame f){
        id = i ;
        ma = m ; 
        fr = f ; 
    }
    
    public void actionPerformed(ActionEvent e){
        
        int n = Integer.parseInt(id.getText()) ; 
       Citoyen c =  ma.getcitoyen(n);

       ///je gère le cas où !un citoyen n'existe pas 
       if(c!=null){ 
       System.out.println("citoyen n'est pas null "); 
       String sexe = c.info_sexe() ; ///info_sexe() est une methode dans citoyen qui retourne un string 
       String etat = ma.etatcivil(c) ; 
       String conjoint =null ;
       System.out.println(etat);
       
    ////pour pouvoir mettre le nom du conjoint 
       if(etat=="Marié"){ 
        int length = c.listemariage.size();
        conjoint = c.listemariage.get(length-1).épouse.Prenom;}
        else if(etat=="Mariée"){
            int length = c.listemariage.size() ; 
            conjoint = c.listemariage.get(length-1).époux.Prenom ; }
        
        else {conjoint = "null" ;}
    System.out.println(conjoint) ; 


     new VueCivil(id.getText() ,c.Prenom , c.nom , c.naiss.date,sexe,etat,conjoint, ma) ; 
    System.out.println("La vue s'affiche");
       }else { new VueErreur(ma);
        System.out.println("Citoyen est null") ; }
    }


    }

  
    

