package Controleur;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import Model.Mairie;
import Vue.VueDivorce;
import Vue.VueEtatCiv;
import Vue.VueMariage;
import Vue.VueNaissance;
import Vue.VueSaisieCit;
import Vue.VueCitoyen;


/// Lien avec FenetreMairie 

public class ClickButton implements ActionListener {
    Mairie ma ; 
    public ClickButton(Mairie m ){
        ma = m ; 
    }
   
    public void actionPerformed(ActionEvent e){
        
        JButton recupButton = (JButton) e.getSource() ; 
        if(recupButton.getText()=="Déclarer un nouveau Mariage"){
           new VueMariage(ma) ; 
        }
        else if(recupButton.getText()=="Déclarer un divorce "){
            new VueDivorce(ma) ;
        }
        else if(recupButton.getText()=="Enregistrer une naissance"){
            new VueNaissance(ma);
        }
        else if(recupButton.getText()=="Consulter l'état civil"){
            new VueEtatCiv(ma) ; 
        }
        else if(recupButton.getText()=="Consulter la liste des citoyens "){
          
            
            new VueCitoyen(ma) ; 
        }
        else if(recupButton.getText()=="Ajouter un citoyen"){
            new VueSaisieCit(ma);
        }
    }
    
}
