package Model ; 
import Vue.FenetreMairie;
//import Vue.VueCitoyen;

public class Main {
    public static void main (String[] arg) {
        //TODO Auto-generated method stub
        Mairie mair = new Mairie("EVRY") ; 

         
        //VueNaissance v = new VueNaissance(mair) ; 
        
    
      /*Citoyen c1 = new Homme("Pascal","Petit",mair);
        Citoyen c2 = new Homme("Tareck","Melliti",mair);
        Citoyen c3 = new Femme("Sernella","Cerrito",mair);
        Citoyen c4 = new Femme("Anna","Petit",mair)  ;
        mair.ajoutCitoyen(c1);
        mair.ajoutCitoyen(c2);
        mair.ajoutCitoyen(c3);
        mair.ajoutCitoyen(c4);*/

        FenetreMairie m = new FenetreMairie(mair) ;
         
        // VueCitoyen vu = new VueCitoyen(mair) ;
       // VueSaisieCit vue = new VueSaisieCit(mair) ; 
        //VueMariage vuu = new VueMariage(mair) ; 
        //VueDivorce vuuu = new VueDivorce(mair) ; 
       // VueEtatCiv vuue = new VueEtatCiv(mair);
        //VueCivil vuuue = new VueCivil(mair) ; 




    }
    
}
