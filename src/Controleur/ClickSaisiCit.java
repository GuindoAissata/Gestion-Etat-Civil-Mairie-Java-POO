package Controleur;


import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JFrame;
import javax.swing.JTextField;

import Model.Mairie;
import Model.Naissance;
import Vue.VueAjoutReussi;
import Vue.VueErreurSexe;
import Model.Citoyen; 
import Model.Homme ; 
import Model.Femme ; 
import Model.Naissance;

//Lien avec VueSaisiCit

public class ClickSaisiCit implements ActionListener  {
    JTextField prenom ; 
    JTextField nom ; 
    JTextField sexe ;
    JTextField date ;  
    JTextField prenom_pere ; 
    JTextField prenom_mere  ; 
    JTextField nom_mere ; 
    JTextField ville ; 
    JFrame fr ; 
    Mairie ma ; 
    public ClickSaisiCit(JTextField a , JTextField b ,JTextField s,JTextField d , JTextField pe,JTextField pm, JTextField nm,JTextField v , Mairie m , JFrame f){
        prenom = a ; 
        nom = b ; 
        sexe = s ; 
        date = d ; 
        prenom_pere = pe ; 
        prenom_mere = pm ;
        nom_mere = nm ; 
        ville = v ;  
        fr = f ;
        ma = m ;  }
         public void actionPerformed(ActionEvent e ){
            String pr = prenom.getText() ; 
            String no = nom.getText() ; 
            String dat = date.getText();
            String  prenomp = prenom_pere.getText(); 
            String  prenom_m = prenom_mere.getText();
            String nom_m = nom_mere.getText() ; 
            String vil = ville.getText();
            Citoyen c = null ; 

            if(sexe.getText().equals("F") || sexe.getText().equals("M")){ 

            if(sexe.getText().equals("M")){
                c = new Homme(pr , no , ma) ;
                System.out.println("Création  réussi : C'est un homme et son id est : "+c.id) ; 

            }
            else if(sexe.getText().equals("F")){
                c = new Femme(pr , no , ma) ; 
                System.out.println("Création  réussit : Cest une femme et son id est : " +c.id) ; 

            }

            if(c!= null){

                /// On cree un Homme = pere et une Femme =mere qu'on va donner en attribut à la naiussance qu'on va créer 
                /// ici puisque je dois créer un homme et une femme donc l'incrément de créer un citoyen ser toujours de 3 
               Femme  mere = new Femme(prenom_m , nom_m,ma) ; 
               Homme pere = new Homme(prenomp,no,ma)  ; //no se sera directement le nom de l'enfant (puisque nom pere=nom enfant)

        
             ma.ajoutCitoyen(c);
             ///je cree une nouvelle naissance et je l'attribue à naiss qui est un attribut du citoyen 
             Naissance na = new Naissance(dat , c , mere , pere , vil , ma) ; 
             c.declat_naissance(na) ; 
            System.out.println("ajout réussit de  :" +c.id) ; 
            //ce test me permet de pointer sue la naissance du citoyen et voir si naiss a bien été crée ou pas 
            System.out.println("Il est né en :" + c.naiss.date + "  A "+c.naiss.ville +" le nom de son pere est "+c.naiss.pere.nom) ;
              
            new VueAjoutReussi(ma); }
            else {System.out.println("Erreuer lors de de l'ajout ") ; }


            // on ferme la fenêtre 
            fr.dispose();
            System.out.println("Fenetre fermée ");


        }else { new VueErreurSexe(ma) ; 
            System.out.println("Erreur de création") ; }
    } 
    }

    
    

