package Controleur;
import javax.swing.* ; 
import java.awt.event.*;

//// Lien avec VueCitoyen 

public class ClickRetour implements ActionListener {
    JFrame fr ; 
    public ClickRetour(JFrame contenu){
       fr = contenu ; 
    }

    public void actionPerformed(ActionEvent e ){
        //JButton source = (JButton) e.getSource();

        //if(source.getText() =="Retour"){
            fr.dispose() ; 
       // }
    }
    
}
