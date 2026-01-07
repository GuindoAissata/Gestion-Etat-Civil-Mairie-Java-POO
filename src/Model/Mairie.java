package Model;

//import java.io.*;
import java.util.*;

/**
 * 
 */
public class Mairie {

    /**
     * Default constructor
     */
    public Mairie() {
    }

    /**
     * 
     */
    public String ville;

    /**
     * 
     */
    public Vector <Citoyen> list_Cit = new Vector<Citoyen> ();

    /**
     * 
     */
    public Vector <Decès> listedecès = new Vector <Decès> () ;

    /**
     * 
     */
    public Vector <Mariage> listemariage = new Vector <Mariage> ()  ;

    /**
     * 
     */
    public Vector <Divorcer> listedivorce = new Vector <Divorcer> () ;

    /**
     * 
     */
    public Vector <Naissance> listenaissance = new Vector <Naissance> ();

    public Mairie ( String v ){// car les autres cardinalités ont pour min= 0 
        ville = v ; 
    }


    public void ajoutCitoyen(Citoyen c){
    list_Cit.add(c);

    }
    
    ///pour trouver un citoyen à partir de son id 

    public Citoyen getcitoyen(int j){
        if(list_Cit.size()==0) return null ; 
        for(int i=0; i<list_Cit.size();i++){
           if (list_Cit.get(i).id  == j){
            return list_Cit.get(i);
           }

        } return null ; 

    
    }
    //// pour trouver un mariage  à partir de l'id du monsieur et de la dame 
    public Mariage getMariage(int j1 ,int j2){
        if(listemariage.size()==0) return null ; 
        for(int i = 0 ; i< listemariage.size() ; i++){
            if(listemariage.get(i).époux.id == j1 &&  listemariage.get(i).épouse.id == j2){
                return listemariage.get(i) ; 
            }
        }
        return null ; 
    }
    
    public String ToString(){
        if(list_Cit.size()==0) return "" ; 
        String liste= "" ;

        for(int i=0;i<list_Cit.size();i++){
           liste +="{"+ list_Cit.get(i).ToString() +"}";
        } 
        return liste ; 
        
    }
    //
    public void ajoutDeces( Decès d ){
    listedecès.add(d);
     }
    public void ajoutMariage(Mariage m){
    listemariage.add(m);

    }
    public void ajoutDivorce(Divorcer d){
    listedivorce.add(d);

    }
    public void ajoutNaissance(Naissance n ){
    listenaissance.add(n);

    }
    public void get_all(){
        for (int i = 0; i<list_Cit.size(); i++){
            list_Cit.get(i);
        }
    }



     public String etatcivil(Citoyen c){
        int n= c.listemariage.size();
        if(n==0) return "Célibataire" ; 
    
    if(c.estmarier()){ 
       Mariage m=  c.listemariage.get(n-1);
       // il veut qu'on mette la partie instance of  dzns homme et femme comme une methode(isveuf) et on le met 
       // en abstrait dans citoyen et aptreès on fait appel juste à la fonction pour lui demander e

        if(c instanceof  Homme){ 
           if(m.épouse.estmort()){
             return "Veuf";
           } else{
            return "Marié";
            
           }
          
        }
        else{
            if(m.époux.estmort()){
            return "Veuve";
            }
            else{
                return "Mariée";

            }
        }


    }


     
    else{ return"Divorcé(e)"  ; }
         
    }




}