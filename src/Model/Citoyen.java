package Model;

//import java.io.*;
import java.util.*;

/**
 * 
 */
public abstract class Citoyen {

    /**
     * Default constructor
     */
    public Citoyen() {
    }

    /**
     * 
     */
    public static int incr = 1 ; 
    public int id;

    /**
     * 
     */
    public String nom;

    /**
     * 
     */
    public String Prenom;

    /**
     * 
     */
    public Naissance naiss;

    /**
     * 
     */
    public Mairie mairie;

    /**
     * 
     */
    public Decès deces= null;

     public Vector <Naissance> listenaissance = new Vector <Naissance>()  ;
     public Vector <Mariage> listemariage = new Vector <Mariage>() ;


     ///////modif

    public void ajoutNaissance(Naissance n){
    listenaissance.add(n);

    }

    public void ajoutMariage(Mariage m  ){
    listemariage.add(m);

    } 



    public Citoyen(String p , String n , Mairie m ) {
        id = incr ;  incr ++ ; 
        nom = n ; 
        Prenom = p ; 
       // naiss = na ; 
        mairie =  m ; 

    }
    ///modif
    public void declat_naissance(Naissance na){
        this.naiss = na ; 
    }
    public Naissance getnaissance(){
        return naiss ;
    }
    public String ToString(){
        return id+"  "+Prenom +"  "+nom + " "+"sexe : " + this.info_sexe() ;//}
    
    }
    /////Pour trouver le sexe d'un citoyen 
    public String info_sexe(){
        if(this instanceof Homme){
            return "M" ; 
        }else {return "F" ;}
    }

    ///
    public boolean estmort (){
        if (deces == null) return false;
        return true;
    }

    public void declaMort(Decès d)
    {deces=d;}


    public abstract boolean estmarier();


    

         
    

 }


