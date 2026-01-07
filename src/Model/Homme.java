package Model;

/**
 * 
 */
public class Homme extends Citoyen {

    /**
     * Default constructor
     */
    public Homme() {
    }

    /**
     * 
     */
   /*/// public Vector <Naissance> listenaissance = Vector <Naissance> () ;

    
    public Vector <Mariage> listemariage = Vector <Mariage> () ;

    public void ajoutNaissance(Naissance n){
    listenaissance.add(n);

    }

    public void ajoutMariage(Mariage m  ){
    listemariage.add(m);

    }*///
///modifie
    public Homme(String p , String n , Mairie m){
        super(p,n,m) ;
    }
    //
    public  boolean estmarier(){
        ///si la liste de mariage du monsieur est vide alors il n'a jamais été marié don false 
            int n = listemariage.size() ; 
            if (n==0 ){  return false ; }
            else {
           // for(int i= 0 ; i < listemariage.size() ; i++){
            /// j'ai fait n-1 car c'est le dernier mariage qui compte , si le dernier mariage est divorcé alors il est divorcé 
            // sinon il est marié 
                if(! listemariage.get(n-1).estDivorcer()) return true;
             //}
             return false;
        }
    }
}


    

