package Model;

//import java.io.*;
import java.util.*;

/**
 * 
 */
public class Decès {

    /**
     * Default constructor
     */
    public Decès() {
    }

    /**
     * 
     */
    public Date dateDec;

    /**
     * 
     */
    public Citoyen  cit ;

    /**
     * 
     */
    public Mairie mairie;


    public Decès ( Date d , Citoyen c, Mairie m){
        dateDec = d ; 
        cit = c ; 
        mairie =  m ; 
    }
    }

