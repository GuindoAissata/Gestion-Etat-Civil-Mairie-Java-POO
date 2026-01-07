package Vue;
import javax.swing.* ;

import Controleur.ClickButton;
import Controleur.ClickQuitter;
import Model.Mairie;

import java.awt.*;
import java.awt.event.ActionListener;

public class FenetreMairie extends JFrame { 
JLabel aff ; 
JLabel l ; 
JLabel e ; 
JLabel f ; 

JButton mariage = new JButton("Déclarer un nouveau Mariage") ; 
JButton divorce = new JButton("Déclarer un divorce ");
JButton naissance = new JButton("Enregistrer une naissance") ;
JButton etatcivil = new JButton("Consulter l'état civil");
JButton listecit = new JButton("Consulter la liste des citoyens ");
JButton saisicit = new JButton("Ajouter un citoyen");
JButton quitter = new JButton("Quitter le programme") ;  
Mairie m ; 



public FenetreMairie(Mairie ma){ 
    m = ma ; 
aff = new JLabel("MAIRIE D'EVRY") ; 
l = new JLabel("Liberté") ; 
e = new JLabel("Egalité") ; 
f = new JLabel("Fraternité") ; 

l.setHorizontalAlignment(SwingConstants.CENTER) ;
l.setFont(new Font("Serif",Font.BOLD,15)) ; 
l.setForeground(Color.BLACK) ; 
e.setHorizontalAlignment(SwingConstants.CENTER) ;
e.setFont(new Font("Serif",Font.BOLD,15)) ; 
e.setForeground(Color.BLACK) ; 
f.setHorizontalAlignment(SwingConstants.CENTER) ;
f.setFont(new Font("Serif",Font.BOLD,15)) ; 
f.setForeground(Color.BLACK) ; 






aff.setHorizontalAlignment(SwingConstants.CENTER) ;
aff.setFont(new Font("Serif",Font.BOLD,20));//police et taille du titre 
aff.setForeground(Color.BLACK);// ecriture du titre en blanc
this.setTitle("Gestion de la mairie");
GridLayout sp1 = new GridLayout( 11,1);
GridLayout sp3 = new GridLayout(2 ,1);
GridLayout sp4 = new GridLayout(4,1);
FlowLayout sp2 = new FlowLayout() ; 
//couleur du panel principal 
JPanel principal = new JPanel();
//principal.setBackground(Color.BLUE);
principal.add(aff,BorderLayout.CENTER) ; //ajoute le titre dans le paneel et le centre en même temps 
principal.add(l ,BorderLayout.CENTER ) ; 
principal.add(e ,BorderLayout.CENTER ) ; 
principal.add(f ,BorderLayout.CENTER ) ; 
principal.setLayout(sp4);
// couleur poour les boutouns 

mariage.setBackground(Color.CYAN);
mariage.setForeground(Color.WHITE);

divorce.setBackground(Color.CYAN);
divorce.setForeground(Color.WHITE);

naissance.setBackground(Color.CYAN);
naissance.setForeground(Color.WHITE);

etatcivil.setBackground(Color.CYAN);
etatcivil.setForeground(Color.WHITE);

listecit.setBackground(Color.CYAN);
listecit.setForeground(Color.WHITE);

saisicit.setBackground(Color.CYAN);
saisicit.setForeground(Color.WHITE);

quitter.setForeground(Color.WHITE) ;
quitter.setBackground(Color.RED); 



principal.setLayout(sp1);
getContentPane().add(principal);
principal.add(mariage);
principal.add(divorce);
principal.add(naissance);
principal.add(etatcivil) ; 
principal.add(listecit) ; 
principal.add(saisicit) ; 
principal.add(quitter) ; 
//Listener button 
ClickButton Listenerbuttons = new ClickButton(ma);
mariage.addActionListener(Listenerbuttons);
divorce.addActionListener(Listenerbuttons);
naissance.addActionListener(Listenerbuttons);
etatcivil.addActionListener(Listenerbuttons);
listecit.addActionListener(Listenerbuttons);
saisicit.addActionListener(Listenerbuttons);




//Listener quitter 
ClickQuitter Listenerquitter = new ClickQuitter() ; 
quitter.addActionListener(Listenerquitter);

this.setSize(600, 400);
this.setLocationRelativeTo(null);


//this.pack();
this.show();
this.setResizable(true);
}




}














    

