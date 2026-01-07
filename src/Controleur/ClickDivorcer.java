package Controleur;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent ;

import javax.swing.JFrame;
import javax.swing.JTextField;

import Model.Citoyen;
import Model.Divorcer;
import Model.Mairie;
import Model.Mariage;
import Vue.VueAjoutReussi;
import Vue.VueErreur;
import Vue.VueErreurDivorcer;

/// Lien avec VueDivorce

public class ClickDivorcer implements ActionListener {
    JTextField idMr ; 
    JTextField idMme ; 
    JTextField date ; 
    JFrame fr ; 
    Mairie ma ; 
    public ClickDivorcer(JTextField a , JTextField b , JTextField d , Mairie m ,JFrame f){
        idMr = a ; 
        idMme = b ; 
        date = d ; 
        ma = m ; 
        fr = f ;}
        public void actionPerformed(ActionEvent e){
            int n1 = Integer.parseInt(idMr.getText()) ; 
            int n2 = Integer.parseInt(idMme.getText()) ; 
            String da = date.getText();

            // je dois gérer le cas où le citoyen n'existe pas 
            Citoyen c1 = ma.getcitoyen(n1) ; 
            Citoyen c2 = ma.getcitoyen(n2) ; 

            if(c1 != null && c2 != null){
            //on trouve le mariage en question avec les id de MR et Mme donné dans le JTextField
            Mariage mariage = ma.getMariage(n1, n2);


            //Je dois gerer le cas les personnes ne sont pas mariées 
            ///car si mariage est null ça veut dire que la fonction getMariage a retouné null donc ya pas de maraige de ces deux personnes 
            /// et si estDivorcer est vrai ça veut dire qu'ils sont déja divorcé donc message d'erreur
            if(mariage !=null){ 
            if(mariage.estDivorcer()==false ){

            // On cree un new divorce
            Divorcer divorce = new Divorcer(da,mariage ,ma) ; // On cree un new divorce 

            ma.ajoutDivorce(divorce);//on ajoute le divorce dans la liste de divorce 
            mariage.declaDivorce(divorce);// on declare un divorce donc l'attribut divorce dans mariage qui etait null et il prendra la valeur divorce maintenant 
            
            System.out.println("Ils sont divorcé ");
            new VueAjoutReussi(ma) ; 

            //Fermer la fenêtre 
            fr.dispose(); 
            System.out.println("Fenêtre fermée");
            } else {
                new VueErreurDivorcer(ma) ; } 
                
        } else { new VueErreurDivorcer(ma);} 
        }
            else { new VueErreur(ma);} 





        }


    }
    

