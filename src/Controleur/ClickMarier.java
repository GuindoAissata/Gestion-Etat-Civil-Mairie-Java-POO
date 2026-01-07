package Controleur;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JTextField;

import Model.Citoyen;
import Model.Femme;
import Model.Homme;
import Model.Mairie;
import Model.Mariage;
import Vue.VueAjoutReussi;
import Vue.VueErreur;
import Vue.VueErreurMarier;

/// Lien avec VueMarier 

public class ClickMarier implements ActionListener{
Mairie ma ;
JTextField idMr ;
JTextField idMme ;
JTextField date ; 
JFrame fr ; 
public ClickMarier(JTextField a , JTextField b , JTextField d , Mairie m,JFrame f){
    idMr = a; 
    idMme = b;
    date = d ; 
    ma = m;  
    fr = f ; 

}
    public void actionPerformed(ActionEvent e ){
         
//////////////////pour le debogage 
           System.out.println("idMr" + idMr) ; 
           System.out.println("idMm" + idMme) ; 
           System.out.println("date" + date);
           System.out.println("fr" + fr) ; 
////////////////////////////////

            String convert1 =  idMr.getText();
            int n1 = Integer.parseInt(convert1) ; 
            String convert2 = idMme.getText() ; 
            int n2 = Integer.parseInt(convert2);
           String recup = date.getText();
            //SimpleDateFormat format = new SimpleDateFormat("jj/mm/aaaa") ; 
           // Date da = format.parse(recup,new ParsePosition(0)) ; 

            //On retrouve les citoyens à partir de leur id renseigné dans le JTextField 
           Citoyen   homme  = ma.getcitoyen(n1); 
            Citoyen   femme = ma.getcitoyen(n2);

            ////je vais gérer le cas où on renseigne des personnes qui n'existent pas 
            if(homme != null && femme !=null){

            /// if c'est pour gerer le cas où on reseigne des personnes déjà mariées 
            if(homme.estmarier()==false && femme.estmarier()==false){

            Mariage mariage = new Mariage(recup,(Femme)femme,(Homme)homme,ma); //on cree un new mariage 
            homme.ajoutMariage(mariage); //on ajoute le mariage en question dans le tableau de mariage du monsieur 
            femme.ajoutMariage(mariage);// on ajoute le mariage dans le tableau de mariage de la dame 
            ma.ajoutMariage(mariage); // On ajoute le mariage dans la liste des mariages de la mairie 

            System.out.println("Mariage ajouté") ; 
            new VueAjoutReussi(ma);

            // Fermez la fenêtre
            fr.dispose();
            System.out.println("Fenêtre fermée") ; 
            } 
            else { new VueErreurMarier(ma) ; }
    } else { new VueErreur(ma) ; }
}
    
}
