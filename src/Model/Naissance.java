package Model;

//import java.io.*;
import java.util.*;

/**
 * 
 */
public class Naissance {

    /**
     * Default constructor
     */
    public Naissance() {
    }

    /**
     * 
     */
    public String date;

    /**
     * 
     */
    public Citoyen cit;

    /**
     * 
     */
    public Femme mere;

    /**
     * 
     */
    public Homme pere;

    /**
     * 
     */
    public Mairie mairie;
    public String ville ; 




    public Naissance( String d ,  Citoyen c , Femme m , Homme p , String v  , Mairie ma){
        date = d ; 
        cit = c ; 
        mere = m ; 
        pere = p ; 
        ville = v ; 
        mairie = ma ; 
    }

}