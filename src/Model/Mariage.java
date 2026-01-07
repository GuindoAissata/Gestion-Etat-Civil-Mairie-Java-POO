package Model;

//import java.io.*;
import java.util.*;

/**
 * 
 */
public class Mariage {

    /**
     * Default constructor
     */
    public Mariage() {
    }

    /**
     * 
     */
    public String dateMar;

    /**
     * 
     */
    public Divorcer divorce = null;

    /**
     * 
     */
    public Femme épouse;

    /**
     * 
     */
    public Homme époux;

    /**
     * 
     */
    public Mairie mairie;

    public Mariage(String d , Femme e , Homme h, Mairie m ){
        dateMar = d ; 
        épouse = e ; 
        époux = h ; 
        mairie = m ; 
    }
    public  boolean estDivorcer(){
        if (divorce == null) return false ; 
        return true; 
    }
    public void declaDivorce(Divorcer d){
        divorce = d ;  
    }

}