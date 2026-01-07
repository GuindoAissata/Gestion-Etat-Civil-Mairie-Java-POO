package Model;

//import java.io.*;
import java.util.*;

/**
 * 
 */
public class Divorcer {

    /**
     * Default constructor
     */
    public Divorcer() {
    }

    /**
     * 
     */
    public String dateDiv;

    /**
     * 
     */
    public Mariage mariage;

    /**
     * 
     */
    public Mairie mairie;

    
    public Divorcer(String d , Mariage mr , Mairie m  ){
        dateDiv =  d ; 
        mariage = mr ; 
        mairie = m ; 
    } 
}