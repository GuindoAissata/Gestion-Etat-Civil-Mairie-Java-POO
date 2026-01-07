package Controleur;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JFrame;
import javax.swing.JTextField;

import Model.Mairie;
import Model.Naissance;
import Vue.VueErreurSexe;
import Model.Homme ; 
import Model.Femme ; 
import Model.Citoyen; 
import Vue.VueAjoutReussi ;  
// Lien avec VUeNaissance

public class ClickNaissance  implements ActionListener {
    JTextField idma ; 
    JTextField idpa ; 
    JTextField date ; 
    JTextField nom;
    JTextField prenom ; 
    JTextField sexe ; 
    JFrame fr ; 
    Mairie ma ; 
    public ClickNaissance(JTextField a , JTextField b , JTextField d , JTextField p , JTextField n , JTextField s , Mairie m , JFrame f){
        idma = a ; 
        idpa = b ; 
        date = d ; 
        prenom = p ; 
        nom = n ;
        sexe = s ;  
        ma = m ; 
        fr = f ; 

    }

    public void actionPerformed(ActionEvent e){
        int ma_id = Integer.parseInt(idma.getText());
        int pa_id = Integer.parseInt(idpa.getText()) ; 
        String da = date.getText();
        String no = nom.getText() ; 
        String pr = prenom.getText(); 
        String vil = ma.ville ; 
       // String sex = sexe.getText() ; 

        ///Trouver le pere et la mere à partir de leur id donné dans le JTextField 
        Femme mere = (Femme) ma.getcitoyen(ma_id) ; //getcitoyen retourne un type Citoyen donc je mets entre parenthèse devant chaque 
        Homme pere = (Homme) ma.getcitoyen(pa_id) ; // attribut son type (Homme) ou (Femme)

         if(sexe.getText().equals("F")|| sexe.getText().equals("M")){ 

        // creation d'un new citoyen 
        Citoyen c = null ; 

        if(sexe.getText().equals("M")){ //si sex est M on crée un homme sinon une femme 
            c = new  Homme(pr,no,ma) ; 

         System.out.println("création réussi : c'est un garçon et son id est :" +c.id) ; 
    }
        else if(sexe.getText().equals("F")){ 
            c = new Femme(pr,no,ma);
         System.out.println("création réussi : c'est une fille et son id est :" +c.id) ; 
    }

         /// On crée maintenant une nouvelle naissance et on l'ajoute dans liste naissance 
         Naissance na = new Naissance(da,c,mere,pere , vil,ma) ;
         ma.ajoutNaissance(na) ;
 
          ///ajout du nouveau né dans list_Cit  
         ma.ajoutCitoyen(c);
         System.out.println("Ajout réussi son id est :" +c.id) ;

         //// je donne une valeur à l'attribut naiss du nouveau citoyen créé 
         c.declat_naissance(na) ; 

         new VueAjoutReussi(ma);
        

        // Ensuite on ferme la fenêtre 
        fr.dispose() ; 
        System.out.println("Fenetre Fermée") ; 
  
    } else {  new VueErreurSexe(ma) ; 
        System.out.println("erreur de création d'un citoyen ") ; }
    }
}
    

